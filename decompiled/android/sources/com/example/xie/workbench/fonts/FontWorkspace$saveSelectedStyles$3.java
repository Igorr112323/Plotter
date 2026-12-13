package com.example.xie.workbench.fonts;

import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.auth.FontCloudClient;
import com.example.xie.workbench.fonts.FontWorkspace;
import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, m457l = {996, 1000, PointerIconCompat.TYPE_HELP, PointerIconCompat.TYPE_ALL_SCROLL, PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW}, m458m = "invokeSuspend", m459n = {"task", "api", "style", "owner", "completed", "task", "api", "style", "owner", "reservation", "registered", "completed", "task", "api", "style", "owner", "reservation", "registered", "data", "glyphs", "completed", "task", "api", "style", "owner", "reservation", "registered", "data", "glyphs", "completed", "task", "api", "style", "owner", "reservation", "registered", "e", "completed"}, m460s = {"L$0", "L$1", "L$3", "L$4", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$saveSelectedStyles$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onSaved;
    final /* synthetic */ List<FontWorkspace.GeneratedStyle> $styles;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$saveSelectedStyles$3(FontWorkspace fontWorkspace, List<FontWorkspace.GeneratedStyle> list, Function0<Unit> function0, Continuation<? super FontWorkspace$saveSelectedStyles$3> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
        this.$styles = list;
        this.$onSaved = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$saveSelectedStyles$3(this.this$0, this.$styles, this.$onSaved, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$saveSelectedStyles$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x01d8, code lost:
    
        if (r3 == r2) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0340  */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x02d1 -> B:17:0x0075). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$1", m455f = "FontWorkspace.kt", m456i = {0, 1, 1}, m457l = {1005, PointerIconCompat.TYPE_CELL}, m458m = "invokeSuspend", m459n = {"single", "font", "single"}, m460s = {"I$0", "L$0", "I$0"})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$1 */
    static final class C13271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<Character, List<PenStroke>> $glyphs;
        final /* synthetic */ GlyphProject $owner;
        final /* synthetic */ Ref.BooleanRef $registered;
        final /* synthetic */ JSONObject $reservation;
        final /* synthetic */ FontWorkspace.GeneratedStyle $style;
        final /* synthetic */ CoroutineContext $task;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C13271(FontWorkspace.GeneratedStyle generatedStyle, Ref.BooleanRef booleanRef, FontWorkspace fontWorkspace, JSONObject jSONObject, Map<Character, ? extends List<PenStroke>> map, GlyphProject glyphProject, CoroutineContext coroutineContext, Continuation<? super C13271> continuation) {
            super(2, continuation);
            this.$style = generatedStyle;
            this.$registered = booleanRef;
            this.this$0 = fontWorkspace;
            this.$reservation = jSONObject;
            this.$glyphs = map;
            this.$owner = glyphProject;
            this.$task = coroutineContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13271(this.$style, this.$registered, this.this$0, this.$reservation, this.$glyphs, this.$owner, this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (r6 == r1) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instructions count: 391
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3.C13271.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$2", m455f = "FontWorkspace.kt", m456i = {}, m457l = {PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$2 */
    static final class C13282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ JSONObject $reservation;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13282(FontCloudClient fontCloudClient, JSONObject jSONObject, FontWorkspace fontWorkspace, Continuation<? super C13282> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.$reservation = jSONObject;
            this.this$0 = fontWorkspace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13282(this.$api, this.$reservation, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$saveSelectedStyles$3$2$released$1(this.$api, this.$reservation, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JSONObject optJSONObject = ((JSONObject) obj).optJSONObject("entitlement");
            if (optJSONObject == null) {
                return null;
            }
            this.this$0.updateEntitlement(optJSONObject);
            return Unit.INSTANCE;
        }
    }
}
