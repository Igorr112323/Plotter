package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$startCapture$1$response$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class FontWorkspace$startCapture$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    final /* synthetic */ boolean $ai;
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ char $character;
    final /* synthetic */ String $characters;
    final /* synthetic */ boolean $formula;

    /* JADX INFO: renamed from: $p */
    final /* synthetic */ GlyphProject f283$p;
    final /* synthetic */ Set<Character> $recorded;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$startCapture$1$response$1(boolean z, FontCloudClient fontCloudClient, char c, GlyphProject glyphProject, String str, boolean z2, Set<Character> set, Continuation<? super FontWorkspace$startCapture$1$response$1> continuation) {
        super(2, continuation);
        this.$formula = z;
        this.$api = fontCloudClient;
        this.$character = c;
        this.f283$p = glyphProject;
        this.$characters = str;
        this.$ai = z2;
        this.$recorded = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$startCapture$1$response$1(this.$formula, this.$api, this.$character, this.f283$p, this.$characters, this.$ai, this.$recorded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return ((FontWorkspace$startCapture$1$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = this.$formula;
        FontCloudClient fontCloudClient = this.$api;
        return z ? fontCloudClient.glyphSession(this.$character, this.f283$p.getName(), this.$characters) : fontCloudClient.batch(this.$characters, this.f283$p.getName(), this.f283$p.getAuthor(), this.f283$p.getEntryType(), !this.$ai, CollectionsKt.joinToString$default(this.$recorded, "", null, null, 0, null, null, 62, null));
    }
}
