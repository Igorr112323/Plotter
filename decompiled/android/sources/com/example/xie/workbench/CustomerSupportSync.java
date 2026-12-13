package com.example.xie.workbench;

import android.content.Context;
import android.util.AtomicFile;
import androidx.compose.material3.ProgressIndicatorKt;
import com.example.xie.workbench.CustomerSupportSync;
import com.example.xie.workbench.auth.AuthorizationTransport;
import com.example.xie.workbench.auth.HttpsAuthorizationTransport;
import com.example.xie.workbench.auth.ServerProfile;
import com.example.xie.workbench.localization.UiLanguage;
import com.google.android.gms.common.Scopes;
import com.tom_roush.fontbox.afm.AFMParser;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CustomerSupportSync.kt */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportSync;", "", "context", "Landroid/content/Context;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "chat", "Lcom/example/xie/workbench/CustomerSupportChat;", "fetch", "Lkotlin/Function0;", "Lorg/json/JSONObject;", "<init>", "(Landroid/content/Context;Lcom/example/xie/workbench/auth/ServerProfile;Lcom/example/xie/workbench/CustomerSupportChat;Lkotlin/jvm/functions/Function0;)V", "identity", "", "file", "Landroid/util/AtomicFile;", "loadCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CustomerSupportSync {
    public static final int MAX_BYTES = 8388608;
    public static final String PATH = "api/customer-support/knowledge?platform=android";
    private final CustomerSupportChat chat;
    private final Function0<JSONObject> fetch;
    private final AtomicFile file;
    private final String identity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomerSupportSync(Context context, ServerProfile profile, CustomerSupportChat chat, Function0<? extends JSONObject> fetch) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(chat, "chat");
        Intrinsics.checkNotNullParameter(fetch, "fetch");
        this.chat = chat;
        this.fetch = fetch;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = (profile.getUrl() + "|" + profile.getTlsCertificateSha256()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        String joinToString$default = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.CustomerSupportSync$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomerSupportSync.identity$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        this.identity = joinToString$default;
        this.file = new AtomicFile(new File(context.getNoBackupFilesDir(), "customer-support/" + joinToString$default + ".json"));
    }

    public /* synthetic */ CustomerSupportSync(Context context, final ServerProfile serverProfile, CustomerSupportChat customerSupportChat, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, serverProfile, customerSupportChat, (i & 8) != 0 ? new Function0() { // from class: com.example.xie.workbench.CustomerSupportSync$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                JSONObject call$default;
                call$default = AuthorizationTransport.call$default(new HttpsAuthorizationTransport(ServerProfile.this, null, 2, 0 == true ? 1 : 0), CustomerSupportSync.PATH, null, null, 4, null);
                return call$default;
            }
        } : function0);
    }

    static final CharSequence identity$lambda$1(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadCache(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.example.xie.workbench.CustomerSupportSync$loadCache$1
            if (r0 == 0) goto L14
            r0 = r6
            com.example.xie.workbench.CustomerSupportSync$loadCache$1 r0 = (com.example.xie.workbench.CustomerSupportSync$loadCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.example.xie.workbench.CustomerSupportSync$loadCache$1 r0 = new com.example.xie.workbench.CustomerSupportSync$loadCache$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L57
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.example.xie.workbench.CustomerSupportChat r6 = r5.chat
            com.example.xie.workbench.CustomerSupportKnowledge r2 = com.example.xie.workbench.CustomerSupportKnowledge.INSTANCE
            java.util.List r2 = r2.getArticles()
            r6.applyArticles$app(r2)
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.example.xie.workbench.CustomerSupportSync$loadCache$cached$1 r2 = new com.example.xie.workbench.CustomerSupportSync$loadCache$cached$1
            r4 = 0
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L57
            return r1
        L57:
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L60
            com.example.xie.workbench.CustomerSupportChat r5 = r5.chat
            r5.applyArticles$app(r6)
        L60:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.CustomerSupportSync.loadCache(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.example.xie.workbench.CustomerSupportSync$refresh$1
            if (r0 == 0) goto L14
            r0 = r6
            com.example.xie.workbench.CustomerSupportSync$refresh$1 r0 = (com.example.xie.workbench.CustomerSupportSync$refresh$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.example.xie.workbench.CustomerSupportSync$refresh$1 r0 = new com.example.xie.workbench.CustomerSupportSync$refresh$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.example.xie.workbench.CustomerSupportSync$refresh$entries$1 r2 = new com.example.xie.workbench.CustomerSupportSync$refresh$entries$1
            r4 = 0
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L55
            com.example.xie.workbench.CustomerSupportChat r5 = r5.chat
            r5.applyArticles$app(r6)
        L55:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.CustomerSupportSync.refresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: CustomerSupportSync.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportSync$Companion;", "", "<init>", "()V", "PATH", "", "MAX_BYTES", "", "decode", "", "Lcom/example/xie/workbench/CustomerSupportArticle;", "snapshot", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<CustomerSupportArticle> decode(JSONObject snapshot) {
            String str;
            Object obj;
            Regex regex;
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            String jSONObject = snapshot.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String str2 = "Failed requirement.";
            if (bytes.length > 8388608) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            char c = 1;
            if (snapshot.getInt("SchemaVersion") != 1 || snapshot.getString(AFMParser.VERSION).length() > 100) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String str3 = "android";
            if (!Intrinsics.areEqual(snapshot.optString("Platform"), "android")) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            JSONArray jSONArray = snapshot.getJSONArray("Articles");
            if (jSONArray.length() > 200) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Ref.IntRef intRef = new Ref.IntRef();
            char c2 = 0;
            IntRange until = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                String string = jSONObject2.getString("Id");
                Regex regex2 = new Regex("[a-z0-9-]{1,64}");
                Intrinsics.checkNotNull(string);
                if (!regex2.matches(string) || !linkedHashSet.add(string)) {
                    throw new IllegalArgumentException(str2.toString());
                }
                String optString = jSONObject2.optString(PDAnnotationMarkup.RT_GROUP, "windows-web");
                String[] strArr = new String[3];
                strArr[c2] = "common";
                strArr[c] = "windows-web";
                strArr[2] = str3;
                if (!CollectionsKt.listOf((Object[]) strArr).contains(optString)) {
                    throw new IllegalArgumentException(str2.toString());
                }
                String string2 = jSONObject2.getString("Question");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String decode$text = decode$text(intRef, string2, 300);
                String string3 = jSONObject2.getString("Answer");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String decode$text2 = decode$text(intRef, string3, ProgressIndicatorKt.CircularAnimationProgressDuration);
                int i = jSONObject2.getInt("SortOrder");
                if (i < 0 || i >= 10000) {
                    throw new IllegalArgumentException(str2.toString());
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray("Aliases");
                JSONArray jSONArray3 = jSONArray;
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                if (jSONArray2.length() > 20) {
                    throw new IllegalArgumentException(str2.toString());
                }
                IntRange until2 = RangesKt.until(0, jSONArray2.length());
                String str4 = str2;
                Iterator<Integer> it2 = it;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until2, 10));
                Iterator<Integer> it3 = until2.iterator();
                while (it3.hasNext()) {
                    String string4 = jSONArray2.getString(((IntIterator) it3).nextInt());
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    arrayList2.add(decode$text(intRef, string4, 300));
                }
                ArrayList arrayList3 = arrayList2;
                JSONObject jSONObject3 = jSONObject2.getJSONObject("Translations");
                Iterator<String> keys = jSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
                Sequence asSequence = SequencesKt.asSequence(keys);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it4 = asSequence.iterator();
                while (it4.hasNext()) {
                    Object next = it4.next();
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    Iterator it5 = it4;
                    String str5 = (String) next;
                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                    int i2 = i;
                    List drop = CollectionsKt.drop(UiLanguage.getEntries(), 1);
                    String str6 = str3;
                    ArrayList arrayList4 = arrayList;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(drop, 10));
                    Iterator it6 = drop.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(((UiLanguage) it6.next()).name());
                    }
                    if (!arrayList5.contains(str5)) {
                        throw new IllegalArgumentException(str4.toString());
                    }
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(str5);
                    String string5 = jSONObject4.getString("Question");
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String decode$text3 = decode$text(intRef, string5, 600);
                    String string6 = jSONObject4.getString("Answer");
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    linkedHashMap2.put(next, TuplesKt.m451to(decode$text3, decode$text(intRef, string6, 12000)));
                    it4 = it5;
                    i = i2;
                    linkedHashMap = linkedHashMap3;
                    str3 = str6;
                    arrayList = arrayList4;
                }
                String str7 = str3;
                int i3 = i;
                ArrayList arrayList6 = arrayList;
                LinkedHashMap linkedHashMap4 = linkedHashMap;
                Iterator<T> it7 = CustomerSupportKnowledge.INSTANCE.getArticles().iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it7.next();
                    CustomerSupportArticle customerSupportArticle = (CustomerSupportArticle) obj;
                    if (Intrinsics.areEqual(customerSupportArticle.getQuestion(), decode$text) && Intrinsics.areEqual(string, "android-" + customerSupportArticle.getId())) {
                        break;
                    }
                }
                CustomerSupportArticle customerSupportArticle2 = (CustomerSupportArticle) obj;
                if (customerSupportArticle2 == null || (regex = customerSupportArticle2.getPattern()) == null) {
                    regex = new Regex("(?!)");
                }
                arrayList = arrayList6;
                arrayList.add(new Triple(optString, Integer.valueOf(i3), new CustomerSupportArticle(string, decode$text, decode$text2, regex, arrayList3, jSONObject2.getBoolean("Suggested"), linkedHashMap4)));
                jSONArray = jSONArray3;
                linkedHashSet = linkedHashSet2;
                str2 = str4;
                it = it2;
                str3 = str7;
                c = 1;
                c2 = 0;
            }
            String str8 = str2;
            String str9 = str3;
            ArrayList arrayList7 = arrayList;
            if (intRef.element > 1500000) {
                throw new IllegalArgumentException(str8.toString());
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj2 : arrayList7) {
                Triple triple = (Triple) obj2;
                if (Intrinsics.areEqual(triple.getFirst(), "common")) {
                    str = str9;
                } else {
                    str = str9;
                    if (!Intrinsics.areEqual(triple.getFirst(), str)) {
                        str9 = str;
                    }
                }
                arrayList8.add(obj2);
                str9 = str;
            }
            List sortedWith = CollectionsKt.sortedWith(arrayList8, ComparisonsKt.compareBy(new Function1() { // from class: com.example.xie.workbench.CustomerSupportSync$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return CustomerSupportSync.Companion.decode$lambda$12((Triple) obj3);
                }
            }, new Function1() { // from class: com.example.xie.workbench.CustomerSupportSync$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return CustomerSupportSync.Companion.decode$lambda$13((Triple) obj3);
                }
            }));
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
            Iterator it8 = sortedWith.iterator();
            while (it8.hasNext()) {
                arrayList9.add((CustomerSupportArticle) ((Triple) it8.next()).getThird());
            }
            return arrayList9;
        }

        private static final String decode$text(Ref.IntRef intRef, String str, int i) {
            String str2 = str;
            if (!StringsKt.isBlank(str2) && str.length() <= i) {
                for (int i2 = 0; i2 < str2.length(); i2++) {
                    char charAt = str2.charAt(i2);
                    if (!Character.isISOControl(charAt) || StringsKt.contains$default((CharSequence) "\r\n\t", charAt, false, 2, (Object) null)) {
                    }
                }
                intRef.element += str.length();
                return str;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        static final Comparable decode$lambda$12(Triple it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return (Comparable) it.getSecond();
        }

        static final Comparable decode$lambda$13(Triple it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((CustomerSupportArticle) it.getThird()).getId();
        }
    }
}
