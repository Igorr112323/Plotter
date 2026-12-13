package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.tencent.p005mm.opensdk.constants.ConstantsAPI;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.FilesKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontCloudClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000f\b\u0001\u0018\u0000 C2\u00020\u0001:\u0001CB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ4\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\fJ>\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\fJ\u0016\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\fJ\u0016\u0010$\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010%\u001a\u00020\"J \u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fJ\u0018\u0010)\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020\"J\u0016\u0010+\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010,\u001a\u00020\"J\u000e\u0010-\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010.\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\fJ\u0016\u0010/\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"J\u0016\u00100\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0012J\u000e\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\nJ\u0016\u00104\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010!\u001a\u000205J\u0016\u00106\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010,\u001a\u000205J\u0006\u00107\u001a\u00020\nJ\u001e\u00108\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u00109\u001a\u00020\fJ\u000e\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\fJ&\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020\fJ\u0016\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\"J\u000e\u0010B\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, m444d2 = {"Lcom/example/xie/workbench/auth/FontCloudClient;", "", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/auth/FontCloudTransport;", "<init>", "(Lcom/example/xie/workbench/auth/FontCloudTransport;)V", "cancelPendingRequests", "", "search", "", "Lorg/json/JSONObject;", SearchIntents.EXTRA_QUERY, "", "sort", "font", "", "id", "preview", "", HintConstants.AUTOFILL_HINT_PASSWORD, "publish", "fontName", "author", "file", "Ljava/io/File;", "captureSessionId", "batch", "characters", "name", "entryType", "fontEntry", "recorded", "batchStatus", "after", "", "cancelBatch", "batchSynced", "count", "glyphSession", OperatorName.CURVE_TO, "", "glyphStatus", "afterRevision", "acknowledgeGlyph", "revision", "cancelGlyph", "cursiveSession", "cursiveStatus", "finishCursive", "completed", "openComponents", "project", "components", "", "confirmComponents", "entitlement", "reserve", "mode", "release", "token", "commit", "glyphCount", "generationId", "order", "provider", "quantity", "orderStatus", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontCloudClient {
    private final FontCloudTransport transport;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public FontCloudClient(FontCloudTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        this.transport = transport;
    }

    public final void cancelPendingRequests() {
        this.transport.cancelPendingRequests();
    }

    public final List<JSONObject> search(String query, String sort) throws JSONException {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(sort, "sort");
        if (!CollectionsKt.listOf((Object[]) new String[]{"latest", "popular"}).contains(sort)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        JSONArray jSONArray = FontCloudTransport.json$default(this.transport, "api/fonts?search=" + INSTANCE.encode(StringsKt.trim((CharSequence) query).toString()) + "&sort=" + sort, null, null, 6, null).getJSONArray("items");
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getJSONObject(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String strOptString = ((JSONObject) obj).optString("fileName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (StringsKt.endsWith(strOptString, ".gfont", true)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final byte[] font(String id, boolean preview, String password) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.transport.binary("api/fonts/" + INSTANCE.encode(id) + "/" + (preview ? "preview" : "download"), password != null ? new JSONObject().put(HintConstants.AUTOFILL_HINT_PASSWORD, password) : null);
    }

    public static /* synthetic */ JSONObject publish$default(FontCloudClient fontCloudClient, String str, String str2, File file, String str3, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        return fontCloudClient.publish(str, str2, file, str3, str4);
    }

    public final JSONObject publish(String fontName, String author, File file, String password, String captureSessionId) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(file, "file");
        if (password != null && password.length() != 0 && password.length() != 6) {
            throw new IllegalArgumentException("下载密码需6位".toString());
        }
        if (captureSessionId != null) {
            UUID.fromString(captureSessionId);
        }
        String str = password;
        if (str != null && str.length() != 0 && !FontCloudTransport.json$default(this.transport, "api/fonts/capabilities", null, null, 6, null).optBoolean("downloadPasswordSupported")) {
            throw new IllegalStateException("后台尚未启用字体下载密码".toString());
        }
        JSONObject jSONObjectUpload = this.transport.upload(fontName, author, file, password, captureSessionId);
        String strOptString = jSONObjectUpload.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (StringsKt.isBlank(strOptString)) {
            throw new IllegalArgumentException("服务器返回的字体编号无效".toString());
        }
        if (str == null || str.length() == 0 || jSONObjectUpload.optBoolean("isPasswordProtected")) {
            return jSONObjectUpload;
        }
        throw new IllegalStateException("服务器未设置下载密码".toString());
    }

    public static /* synthetic */ JSONObject batch$default(FontCloudClient fontCloudClient, String str, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 8) != 0) {
            str4 = "";
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            str5 = "";
        }
        return fontCloudClient.batch(str, str2, str3, str4, z, str5);
    }

    public final JSONObject batch(String characters, String name, String author, String entryType, boolean fontEntry, String recorded) {
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(recorded, "recorded");
        return FontCloudTransport.json$default(this.transport, "api/handwriting-batch/sessions", new JSONObject().put("characters", characters).put("profileName", name).put("fontEntry", fontEntry).put("author", author).put("entryType", entryType).put("previouslyRecordedCharacters", recorded), null, 4, null);
    }

    public final JSONObject batchStatus(String id, int after) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        return FontCloudTransport.json$default(this.transport, "api/handwriting-batch/sessions/" + INSTANCE.encode(id) + "?afterIndex=" + RangesKt.coerceAtLeast(after, 0), null, null, 6, null);
    }

    public final void cancelBatch(String id) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        FontCloudTransport.json$default(this.transport, "api/handwriting-batch/sessions/" + INSTANCE.encode(id), null, "DELETE", 2, null);
    }

    public final void batchSynced(String id, int count) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        FontCloudTransport.json$default(this.transport, "api/handwriting-batch/sessions/" + INSTANCE.encode(id) + "/sync", new JSONObject().put("syncStatus", "LocalSaved").put("savedCount", count).put("message", "已保存到本机"), null, 4, null);
    }

    public static /* synthetic */ JSONObject glyphSession$default(FontCloudClient fontCloudClient, char c, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return fontCloudClient.glyphSession(c, str, str2);
    }

    public final JSONObject glyphSession(char c, String name, String characters) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(characters, "characters");
        return FontCloudTransport.json$default(this.transport, "api/glyph-capture/sessions", new JSONObject().put("character", String.valueOf(c)).put("profileName", name).put("characters", characters), null, 4, null);
    }

    public static /* synthetic */ JSONObject glyphStatus$default(FontCloudClient fontCloudClient, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return fontCloudClient.glyphStatus(str, i);
    }

    public final JSONObject glyphStatus(String id, int afterRevision) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        return FontCloudTransport.json$default(this.transport, "api/glyph-capture/sessions/" + INSTANCE.encode(id) + (afterRevision > 0 ? "?afterRevision=" + afterRevision : ""), null, null, 6, null);
    }

    public final void acknowledgeGlyph(String id, int revision) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        FontCloudTransport.json$default(this.transport, "api/glyph-capture/sessions/" + INSTANCE.encode(id) + "/acknowledge?revision=" + revision, null, "POST", 2, null);
    }

    public final void cancelGlyph(String id) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        FontCloudTransport.json$default(this.transport, "api/glyph-capture/sessions/" + INSTANCE.encode(id), null, "DELETE", 2, null);
    }

    public final JSONObject cursiveSession(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return FontCloudTransport.json$default(this.transport, "api/cursive-capture/sessions", new JSONObject().put("profileName", name), null, 4, null);
    }

    public final JSONObject cursiveStatus(String id, int after) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        return FontCloudTransport.json$default(this.transport, "api/cursive-capture/sessions/" + INSTANCE.encode(id) + "?afterIndex=" + RangesKt.coerceAtLeast(after, 0), null, null, 6, null);
    }

    public final void finishCursive(String id, boolean completed) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        FontCloudTransport.json$default(this.transport, "api/cursive-capture/sessions/" + INSTANCE.encode(id) + (completed ? "/acknowledge" : ""), null, completed ? "POST" : "DELETE", 2, null);
    }

    public final JSONObject openComponents(JSONObject project) {
        Intrinsics.checkNotNullParameter(project, "project");
        return FontCloudTransport.json$default(this.transport, "api/component-capture/projects", new JSONObject().put("projectId", project.getString("projectId")).put("profileName", project.getString("profileName")).put("author", project.optString("author")).put("catalogVersion", project.getString("catalogVersion")), null, 4, null);
    }

    public final JSONObject components(String id, long after) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        return FontCloudTransport.json$default(this.transport, "api/component-capture/projects/" + INSTANCE.encode(id) + "?afterRevision=" + after, null, null, 6, null);
    }

    public final void confirmComponents(String id, long revision) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        FontCloudTransport.json$default(this.transport, "api/component-capture/projects/" + INSTANCE.encode(id) + "/sync", new JSONObject().put("revision", revision), null, 4, null);
    }

    public final JSONObject entitlement() {
        return FontCloudTransport.json$default(this.transport, "api/ai-fonts/entitlement", null, null, 6, null);
    }

    public final JSONObject reserve(String name, String author, String mode) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return FontCloudTransport.json$default(this.transport, "api/ai-fonts/slots/reserve", new JSONObject().put("fontName", name).put("author", author).put("generationMode", mode).put("captureSessionId", ""), null, 4, null);
    }

    public final JSONObject release(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return FontCloudTransport.json$default(this.transport, "api/ai-fonts/slots/release", new JSONObject().put("reservationToken", token), null, 4, null);
    }

    public final JSONObject commit(String token, File file, int glyphCount, String generationId) throws JSONException {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(generationId, "generationId");
        FontCloudTransport fontCloudTransport = this.transport;
        JSONObject jSONObjectPut = new JSONObject().put("reservationToken", token).put("fileName", file.getName());
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(FilesKt.readBytes(file));
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        JSONObject jSONObjectJson$default = FontCloudTransport.json$default(fontCloudTransport, "api/ai-fonts/slots/commit", jSONObjectPut.put("fileSha256", ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.auth.FontCloudClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FontCloudClient.commit$lambda$8(((Byte) obj).byteValue());
            }
        }, 30, (Object) null)).put("fileSizeBytes", file.length()).put("glyphCount", glyphCount).put("generationId", generationId), null, 4, null);
        if (jSONObjectJson$default.optBoolean("granted")) {
            return jSONObjectJson$default;
        }
        String strOptString = jSONObjectJson$default.optString("message", "额度确认失败，请重试");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        throw new IllegalStateException(strOptString.toString());
    }

    static final CharSequence commit$lambda$8(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final JSONObject order(String provider, int quantity) {
        Object objM8696constructorimpl;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (1 > quantity || quantity >= 6 || !CollectionsKt.listOf((Object[]) new String[]{"alipay", ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE}).contains(provider)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        JSONObject jSONObjectJson$default = FontCloudTransport.json$default(this.transport, "api/ai-fonts/orders", new JSONObject().put("paymentProvider", provider).put("quantity", quantity), null, 4, null);
        String strOptString = jSONObjectJson$default.optString("amount");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        BigDecimal bigDecimalOrNull = StringsKt.toBigDecimalOrNull(strOptString);
        if (jSONObjectJson$default.optInt("quantity") == quantity && StringsKt.equals(jSONObjectJson$default.optString("paymentProvider"), provider, true) && Intrinsics.areEqual(jSONObjectJson$default.optString("currency"), "CNY")) {
            Regex regex = new Regex("[A-Za-z0-9]{1,32}");
            String strOptString2 = jSONObjectJson$default.optString("orderId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            if (regex.matches(strOptString2) && bigDecimalOrNull != null && bigDecimalOrNull.signum() > 0 && bigDecimalOrNull.scale() <= 2) {
                MembershipClient.Companion companion = MembershipClient.INSTANCE;
                String strOptString3 = jSONObjectJson$default.optString("paymentQrContent");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                if (!companion.allowedQr(strOptString3, Intrinsics.areEqual(provider, "alipay") ? "Alipay" : "WeChat")) {
                    throw new IllegalArgumentException("支付地址无效，请重新选择".toString());
                }
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    FontCloudClient fontCloudClient = this;
                    objM8696constructorimpl = Result.m8696constructorimpl(Instant.parse(jSONObjectJson$default.optString("expiresAtUtc")));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                    objM8696constructorimpl = null;
                }
                Instant instant = (Instant) objM8696constructorimpl;
                Instant instantNow = Instant.now();
                if (instant == null || instant.compareTo(instantNow) <= 0 || instant.compareTo(instantNow.plusSeconds(1800L)) >= 0) {
                    throw new IllegalArgumentException("付款订单已过期，请重新选择".toString());
                }
                return jSONObjectJson$default;
            }
        }
        throw new IllegalArgumentException("付款订单信息不一致，请重新选择".toString());
    }

    /* JADX INFO: compiled from: FontCloudClient.kt */
    @Metadata(m443d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m444d2 = {"Lcom/example/xie/workbench/auth/FontCloudClient$Companion;", "", "<init>", "()V", "encode", "", "value", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String encode(String value) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(value, "value");
            String strEncode = URLEncoder.encode(value, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
        }
    }

    public final JSONObject orderStatus(String id) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(id, "id");
        return FontCloudTransport.json$default(this.transport, "api/ai-fonts/orders/" + INSTANCE.encode(id) + "/status", null, null, 6, null);
    }
}
