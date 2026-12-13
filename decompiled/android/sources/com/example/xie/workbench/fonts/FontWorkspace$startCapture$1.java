package com.example.xie.workbench.fonts;

import android.content.Context;
import com.example.xie.workbench.auth.FontCloudClient;
import com.example.xie.workbench.fonts.HandwritingSamplePlan;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$startCapture$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0}, m457l = {Videoio.CAP_PROP_XI_SENSOR_CLOCK_FREQ_INDEX}, m458m = "invokeSuspend", m459n = {"api", "characters", "recorded"}, m460s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class FontWorkspace$startCapture$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $ai;
    final /* synthetic */ char $character;
    final /* synthetic */ boolean $formula;
    final /* synthetic */ String $formulaSet;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f280$p;
    final /* synthetic */ String $password;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$startCapture$1(FontWorkspace fontWorkspace, boolean z, GlyphProject glyphProject, boolean z2, String str, char c, String str2, Continuation<? super FontWorkspace$startCapture$1> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$ai = z;
        this.f280$p = glyphProject;
        this.$formula = z2;
        this.$formulaSet = str;
        this.$character = c;
        this.$password = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$startCapture$1(this.this$0, this.$ai, this.f280$p, this.$formula, this.$formulaSet, this.$character, this.$password, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$startCapture$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String captureLabel;
        Function0 function0;
        FontCloudClient fontCloudClient;
        String characters;
        Object withContext;
        String str;
        Context context;
        JSONObject jSONObject;
        Function0 function02;
        GlyphProject glyphProject;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    function0 = this.this$0.cloud;
                    fontCloudClient = (FontCloudClient) function0.invoke();
                    String str2 = "";
                    if (this.$ai) {
                        context = this.this$0.context;
                        InputStream open = context.getAssets().open("fonts/sample-planner.json");
                        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
                        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            String readText = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            JSONObject jSONObject2 = new JSONObject(readText);
                            HandwritingSamplePlan handwritingSamplePlan = HandwritingSamplePlan.INSTANCE;
                            String entryType = this.f280$p.getEntryType();
                            String str3 = this.this$0.getHandwritingSets().get(this.f280$p.getEntryType());
                            if (str3 != null) {
                                str2 = str3;
                            }
                            HandwritingSamplePlan.Plan plan = handwritingSamplePlan.plan(entryType, str2, this.f280$p.getAiInputs().getScan().keySet(), jSONObject2);
                            this.this$0.setAiCaptureTarget(plan.getTargetCount());
                            if (plan.getTargetReached() && plan.getRecordedCount() >= 50) {
                                FontWorkspace fontWorkspace = this.this$0;
                                fontWorkspace.setStatus(fontWorkspace.getAiCaptureStatus());
                                return Unit.INSTANCE;
                            }
                            if (!plan.getCanCapture()) {
                                throw new IllegalArgumentException("当前字库可用样本不足100字，请使用字体录入".toString());
                            }
                            characters = plan.getCharacters();
                        } finally {
                        }
                    } else {
                        boolean z = this.$formula;
                        FontWorkspace fontWorkspace2 = this.this$0;
                        if (z) {
                            String str4 = fontWorkspace2.getFormulaSets().get(this.$formulaSet);
                            if (str4 == null) {
                                str4 = "";
                            }
                            String str5 = this.f280$p.getRoots().get(this.$formulaSet);
                            if (str5 == null) {
                                str5 = "";
                            }
                            characters = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(str4 + str5 + this.$character)), "", null, null, 0, null, null, 62, null);
                        } else {
                            characters = fontWorkspace2.characters(false);
                        }
                    }
                    String str6 = characters;
                    boolean z2 = this.$ai;
                    GlyphProject glyphProject2 = this.f280$p;
                    Set<Character> keySet = z2 ? glyphProject2.getAiInputs().getScan().keySet() : SetsKt.minus((Set) glyphProject2.getGlyphs().keySet(), (Iterable) this.f280$p.getGenerated());
                    this.L$0 = fontCloudClient;
                    this.L$1 = str6;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(keySet);
                    this.label = 1;
                    withContext = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$startCapture$1$response$1(this.$formula, fontCloudClient, this.$character, this.f280$p, str6, this.$ai, keySet, null), this);
                    if (withContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = str6;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$1;
                    FontCloudClient fontCloudClient2 = (FontCloudClient) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    fontCloudClient = fontCloudClient2;
                    withContext = obj;
                }
                jSONObject = (JSONObject) withContext;
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    FontWorkspace fontWorkspace3 = this.this$0;
                    captureLabel = fontWorkspace3.captureLabel(this.$formula, this.$ai);
                    fontWorkspace3.captureProblem("创建会话", e, captureLabel);
                    FontWorkspace fontWorkspace4 = this.this$0;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "无法开始录入";
                    }
                    fontWorkspace4.setError(message);
                } else {
                    throw e;
                }
            }
            if (!Intrinsics.areEqual(jSONObject.getString("profileName"), this.f280$p.getName())) {
                throw new IllegalArgumentException("录入会话字体不匹配".toString());
            }
            String string = jSONObject.getString("sessionId");
            Intrinsics.checkNotNull(string);
            if (StringsKt.isBlank(string) || string.length() > 128) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String string2 = jSONObject.getString("captureToken");
            Intrinsics.checkNotNull(string2);
            if (StringsKt.isBlank(string2) || string2.length() > 2048) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (Instant.parse(jSONObject.getString("expiresAtUtc")).compareTo(Instant.now()) > 0) {
                function02 = this.this$0.serverUrl;
                URI uri = new URI((String) function02.invoke());
                if (CollectionsKt.listOf((Object[]) new String[]{"localhost", "127.0.0.1", "::1"}).contains(uri.getHost())) {
                    uri = new URI(jSONObject.getString("mobileBaseUrl"));
                }
                if (CollectionsKt.listOf((Object[]) new String[]{"https", "http"}).contains(uri.getScheme()) && uri.getRawUserInfo() == null && uri.getHost() != null) {
                    this.this$0.captureFormula = this.$formula;
                    this.this$0.captureFormulaType = this.$formulaSet;
                    this.this$0.captureFormulaRevision = 0;
                    this.this$0.captureFormulaReceived = SetsKt.emptySet();
                    this.this$0.captureCursive = false;
                    this.this$0.captureComponent = false;
                    this.this$0.captureProject = GlyphProject.copy$default(this.f280$p, null, null, false, null, null, null, null, null, null, null, null, null, this.$password, null, null, false, 61439, null);
                    this.this$0.captureCharacter = Boxing.boxChar(this.$character);
                    this.this$0.captureAi = this.$ai;
                    this.this$0.setCaptureId(string);
                    this.this$0.captureClient = fontCloudClient;
                    this.this$0.setCaptureCount(0);
                    this.this$0.setCaptureTotal(str.length());
                    this.this$0.setCaptureUrl(new URI(uri.getScheme(), null, uri.getHost(), uri.getPort(), this.$formula ? "/glyph-capture.html" : "/handwriting-batch.html", null, null).toASCIIString() + "#id=" + FontCloudClient.INSTANCE.encode(string) + "&token=" + FontCloudClient.INSTANCE.encode(string2));
                    if (this.$ai) {
                        FontWorkspace fontWorkspace5 = this.this$0;
                        fontWorkspace5.setStatus(fontWorkspace5.getAiCaptureStatus());
                    }
                    FontWorkspace fontWorkspace6 = this.this$0;
                    glyphProject = fontWorkspace6.captureProject;
                    Intrinsics.checkNotNull(glyphProject);
                    fontWorkspace6.pollCapture(glyphProject, this.$ai);
                    this.this$0.setBusy(false);
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("录入地址无效".toString());
            }
            throw new IllegalArgumentException("录入会话已过期".toString());
        } finally {
            this.this$0.setBusy(false);
        }
    }
}
