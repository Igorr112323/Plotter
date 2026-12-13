package com.example.xie.workbench;

import android.content.Context;
import android.util.AtomicFile;
import androidx.compose.material3.ProgressIndicatorKt;
import com.example.xie.workbench.auth.AuthorizationTransport;
import com.example.xie.workbench.auth.HttpsAuthorizationTransport;
import com.example.xie.workbench.auth.ServerProfile;
import com.example.xie.workbench.localization.UiLanguage;
import com.google.android.gms.common.Scopes;
import com.tom_roush.fontbox.afm.AFMParser;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CustomerSupportSync.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportSync;", "", "context", "Landroid/content/Context;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "chat", "Lcom/example/xie/workbench/CustomerSupportChat;", "fetch", "Lkotlin/Function0;", "Lorg/json/JSONObject;", "<init>", "(Landroid/content/Context;Lcom/example/xie/workbench/auth/ServerProfile;Lcom/example/xie/workbench/CustomerSupportChat;Lkotlin/jvm/functions/Function0;)V", "identity", "", "file", "Landroid/util/AtomicFile;", "loadCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class CustomerSupportSync {
    public static final int MAX_BYTES = 8388608;
    public static final String PATH = "api/customer-support/knowledge?platform=android";
    private final CustomerSupportChat chat;
    private final Function0<JSONObject> fetch;
    private final AtomicFile file;
    private final String identity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.example.xie.workbench.CustomerSupportSync$loadCache$1 */
    /* JADX INFO: compiled from: CustomerSupportSync.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.CustomerSupportSync", m455f = "CustomerSupportSync.kt", m456i = {}, m457l = {24}, m458m = "loadCache", m459n = {}, m460s = {})
    static final class C18731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18731(Continuation<? super C18731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomerSupportSync.this.loadCache(this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.CustomerSupportSync$refresh$1 */
    /* JADX INFO: compiled from: CustomerSupportSync.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.CustomerSupportSync", m455f = "CustomerSupportSync.kt", m456i = {}, m457l = {44}, m458m = "refresh", m459n = {}, m460s = {})
    static final class C18741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18741(Continuation<? super C18741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomerSupportSync.this.refresh(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomerSupportSync(Context context, ServerProfile profile, CustomerSupportChat chat, Function0<? extends JSONObject> fetch) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(chat, "chat");
        Intrinsics.checkNotNullParameter(fetch, "fetch");
        this.chat = chat;
        this.fetch = fetch;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = (profile.getUrl() + "|" + profile.getTlsCertificateSha256()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String strJoinToString$default = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.CustomerSupportSync$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomerSupportSync.identity$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        this.identity = strJoinToString$default;
        this.file = new AtomicFile(new File(context.getNoBackupFilesDir(), "customer-support/" + strJoinToString$default + ".json"));
    }

    public /* synthetic */ CustomerSupportSync(Context context, final ServerProfile serverProfile, CustomerSupportChat customerSupportChat, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, serverProfile, customerSupportChat, (i & 8) != 0 ? new Function0() { // from class: com.example.xie.workbench.CustomerSupportSync$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AuthorizationTransport.call$default(new HttpsAuthorizationTransport(serverProfile, null, 2, 0 == true ? 1 : 0), CustomerSupportSync.PATH, null, null, 4, null);
            }
        } : function0);
    }

    static final CharSequence identity$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadCache(Continuation<? super Unit> continuation) {
        C18731 c18731;
        if (continuation instanceof C18731) {
            c18731 = (C18731) continuation;
            if ((c18731.label & Integer.MIN_VALUE) != 0) {
                c18731.label -= Integer.MIN_VALUE;
            } else {
                c18731 = new C18731(continuation);
            }
        } else {
            c18731 = new C18731(continuation);
        }
        Object objWithContext = c18731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18731.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            this.chat.applyArticles$app(CustomerSupportKnowledge.INSTANCE.getArticles());
            CoroutineDispatcher io = Dispatchers.getIO();
            CustomerSupportSync$loadCache$cached$1 customerSupportSync$loadCache$cached$1 = new CustomerSupportSync$loadCache$cached$1(this, null);
            c18731.label = 1;
            objWithContext = BuildersKt.withContext(io, customerSupportSync$loadCache$cached$1, c18731);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        List<CustomerSupportArticle> list = (List) objWithContext;
        if (list != null) {
            this.chat.applyArticles$app(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refresh(Continuation<? super Unit> continuation) {
        C18741 c18741;
        if (continuation instanceof C18741) {
            c18741 = (C18741) continuation;
            if ((c18741.label & Integer.MIN_VALUE) != 0) {
                c18741.label -= Integer.MIN_VALUE;
            } else {
                c18741 = new C18741(continuation);
            }
        } else {
            c18741 = new C18741(continuation);
        }
        Object objWithContext = c18741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18741.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io = Dispatchers.getIO();
            CustomerSupportSync$refresh$entries$1 customerSupportSync$refresh$entries$1 = new CustomerSupportSync$refresh$entries$1(this, null);
            c18741.label = 1;
            objWithContext = BuildersKt.withContext(io, customerSupportSync$refresh$entries$1, c18741);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        List<CustomerSupportArticle> list = (List) objWithContext;
        if (list != null) {
            this.chat.applyArticles$app(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CustomerSupportSync.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportSync$Companion;", "", "<init>", "()V", "PATH", "", "MAX_BYTES", "", "decode", "", "Lcom/example/xie/workbench/CustomerSupportArticle;", "snapshot", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<CustomerSupportArticle> decode(JSONObject snapshot) throws JSONException {
            String str;
            Object next;
            Regex regex;
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            String string = snapshot.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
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
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                String string2 = jSONObject.getString("Id");
                Regex regex2 = new Regex("[a-z0-9-]{1,64}");
                Intrinsics.checkNotNull(string2);
                if (!regex2.matches(string2) || !linkedHashSet.add(string2)) {
                    throw new IllegalArgumentException(str2.toString());
                }
                String strOptString = jSONObject.optString(PDAnnotationMarkup.RT_GROUP, "windows-web");
                String[] strArr = new String[3];
                strArr[c2] = "common";
                strArr[c] = "windows-web";
                strArr[2] = str3;
                if (!CollectionsKt.listOf((Object[]) strArr).contains(strOptString)) {
                    throw new IllegalArgumentException(str2.toString());
                }
                String string3 = jSONObject.getString("Question");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String strDecode$text = decode$text(intRef, string3, 300);
                String string4 = jSONObject.getString("Answer");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String strDecode$text2 = decode$text(intRef, string4, ProgressIndicatorKt.CircularAnimationProgressDuration);
                int i = jSONObject.getInt("SortOrder");
                if (i < 0 || i >= 10000) {
                    throw new IllegalArgumentException(str2.toString());
                }
                JSONArray jSONArray2 = jSONObject.getJSONArray("Aliases");
                JSONArray jSONArray3 = jSONArray;
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                if (jSONArray2.length() > 20) {
                    throw new IllegalArgumentException(str2.toString());
                }
                IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
                String str4 = str2;
                Iterator<Integer> it2 = it;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                Iterator<Integer> it3 = intRangeUntil2.iterator();
                while (it3.hasNext()) {
                    String string5 = jSONArray2.getString(((IntIterator) it3).nextInt());
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    arrayList2.add(decode$text(intRef, string5, 300));
                }
                ArrayList arrayList3 = arrayList2;
                JSONObject jSONObject2 = jSONObject.getJSONObject("Translations");
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it4 = sequenceAsSequence.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    Iterator it5 = it4;
                    String str5 = (String) next2;
                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                    int i2 = i;
                    List listDrop = CollectionsKt.drop(UiLanguage.getEntries(), 1);
                    String str6 = str3;
                    ArrayList arrayList4 = arrayList;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
                    Iterator it6 = listDrop.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(((UiLanguage) it6.next()).name());
                    }
                    if (!arrayList5.contains(str5)) {
                        throw new IllegalArgumentException(str4.toString());
                    }
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(str5);
                    String string6 = jSONObject3.getString("Question");
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String strDecode$text3 = decode$text(intRef, string6, 600);
                    String string7 = jSONObject3.getString("Answer");
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    linkedHashMap2.put(next2, TuplesKt.m451to(strDecode$text3, decode$text(intRef, string7, 12000)));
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
                        next = null;
                        break;
                    }
                    next = it7.next();
                    CustomerSupportArticle customerSupportArticle = (CustomerSupportArticle) next;
                    if (Intrinsics.areEqual(customerSupportArticle.getQuestion(), strDecode$text) && Intrinsics.areEqual(string2, "android-" + customerSupportArticle.getId())) {
                        break;
                    }
                }
                CustomerSupportArticle customerSupportArticle2 = (CustomerSupportArticle) next;
                if (customerSupportArticle2 == null || (regex = customerSupportArticle2.getPattern()) == null) {
                    regex = new Regex("(?!)");
                }
                arrayList = arrayList6;
                arrayList.add(new Triple(strOptString, Integer.valueOf(i3), new CustomerSupportArticle(string2, strDecode$text, strDecode$text2, regex, arrayList3, jSONObject.getBoolean("Suggested"), linkedHashMap4)));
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
            for (Object obj : arrayList7) {
                Triple triple = (Triple) obj;
                if (Intrinsics.areEqual(triple.getFirst(), "common")) {
                    str = str9;
                } else {
                    str = str9;
                    if (Intrinsics.areEqual(triple.getFirst(), str)) {
                    }
                    str9 = str;
                }
                arrayList8.add(obj);
                str9 = str;
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList8, ComparisonsKt.compareBy(new Function1() { // from class: com.example.xie.workbench.CustomerSupportSync$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CustomerSupportSync.Companion.decode$lambda$12((Triple) obj2);
                }
            }, new Function1() { // from class: com.example.xie.workbench.CustomerSupportSync$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CustomerSupportSync.Companion.decode$lambda$13((Triple) obj2);
                }
            }));
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it8 = listSortedWith.iterator();
            while (it8.hasNext()) {
                arrayList9.add((CustomerSupportArticle) ((Triple) it8.next()).getThird());
            }
            return arrayList9;
        }

        private static final String decode$text(Ref.IntRef intRef, String str, int i) {
            String str2 = str;
            if (!StringsKt.isBlank(str2) && str.length() <= i) {
                for (int i2 = 0; i2 < str2.length(); i2++) {
                    char cCharAt = str2.charAt(i2);
                    if (!Character.isISOControl(cCharAt) || StringsKt.contains$default((CharSequence) "\r\n\t", cCharAt, false, 2, (Object) null)) {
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
