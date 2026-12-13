package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import com.example.xie.workbench.writing.UserCursiveProfile;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$startCursive$1", m455f = "FontWorkspace.kt", m456i = {0}, m457l = {689}, m458m = "invokeSuspend", m459n = {"api"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$startCursive$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f282$p;
    Object L$0;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$startCursive$1(FontWorkspace fontWorkspace, GlyphProject glyphProject, Continuation<? super FontWorkspace$startCursive$1> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
        this.f282$p = glyphProject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$startCursive$1(this.this$0, this.f282$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$startCursive$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        FontCloudClient fontCloudClient;
        Function0 function02;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            function0 = this.this$0.cloud;
            FontCloudClient fontCloudClient2 = (FontCloudClient) function0.invoke();
            this.L$0 = fontCloudClient2;
            this.label = 1;
            Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$startCursive$1$response$1(fontCloudClient2, this.f282$p, null), this);
            if (withContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            fontCloudClient = fontCloudClient2;
            obj = withContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fontCloudClient = (FontCloudClient) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (!Intrinsics.areEqual(jSONObject.getString("profileName"), this.f282$p.getName())) {
            throw new IllegalArgumentException("连笔字体不匹配".toString());
        }
        JSONArray jSONArray = jSONObject.getJSONArray("phrases");
        IntRange until = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
        }
        if (!Intrinsics.areEqual(arrayList, UserCursiveProfile.INSTANCE.getPhrases())) {
            throw new IllegalArgumentException("服务器短句版本不匹配".toString());
        }
        String string = jSONObject.getString("sessionId");
        UUID.fromString(string);
        String string2 = jSONObject.getString("captureToken");
        Intrinsics.checkNotNull(string2);
        if (StringsKt.isBlank(string2) || string2.length() > 2048) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        function02 = this.this$0.serverUrl;
        URI uri = new URI((String) function02.invoke());
        if (CollectionsKt.listOf((Object[]) new String[]{"localhost", "127.0.0.1", "::1"}).contains(uri.getHost())) {
            uri = new URI(jSONObject.getString("mobileBaseUrl"));
        }
        if (!CollectionsKt.listOf((Object[]) new String[]{"http", "https"}).contains(uri.getScheme()) || uri.getHost() == null || uri.getRawUserInfo() != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.this$0.captureCursive = true;
        this.this$0.captureFormula = false;
        this.this$0.captureComponent = false;
        this.this$0.captureProject = this.f282$p;
        this.this$0.captureClient = fontCloudClient;
        this.this$0.setCaptureId(string);
        this.this$0.setCaptureCount(0);
        this.this$0.setCaptureTotal(8);
        FontWorkspace fontWorkspace = this.this$0;
        String aSCIIString = new URI(uri.getScheme(), null, uri.getHost(), uri.getPort(), "/cursive-capture.html", null, null).toASCIIString();
        FontCloudClient.Companion companion = FontCloudClient.INSTANCE;
        Intrinsics.checkNotNull(string);
        fontWorkspace.setCaptureUrl(aSCIIString + "#id=" + companion.encode(string) + "&token=" + FontCloudClient.INSTANCE.encode(string2));
        this.this$0.pollCursive(this.f282$p);
        return Unit.INSTANCE;
    }
}
