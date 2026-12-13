package com.example.xie.workbench.fonts;

import com.example.xie.workbench.FontManager;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$1$font$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$saveSelectedStyles$3$1$font$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FontManager.ImportedFont>, Object> {
    final /* synthetic */ Map<Character, List<PenStroke>> $glyphs;
    final /* synthetic */ FontWorkspace.GeneratedStyle $style;
    final /* synthetic */ CoroutineContext $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FontWorkspace$saveSelectedStyles$3$1$font$1(FontWorkspace.GeneratedStyle generatedStyle, Map<Character, ? extends List<PenStroke>> map, CoroutineContext coroutineContext, Continuation<? super FontWorkspace$saveSelectedStyles$3$1$font$1> continuation) {
        super(2, continuation);
        this.$style = generatedStyle;
        this.$glyphs = map;
        this.$task = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$saveSelectedStyles$3$1$font$1(this.$style, this.$glyphs, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FontManager.ImportedFont> continuation) {
        return ((FontWorkspace$saveSelectedStyles$3$1$font$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    static final Unit invokeSuspend$lambda$0(CoroutineContext coroutineContext) {
        JobKt.ensureActive(coroutineContext);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FontManager fontManager = FontManager.INSTANCE;
        String name = this.$style.getName();
        String author = this.$style.getAuthor();
        Map<Character, List<PenStroke>> map = this.$glyphs;
        final CoroutineContext coroutineContext = this.$task;
        return FontManager.saveRecorded$default(fontManager, name, author, map, null, new Function0() { // from class: com.example.xie.workbench.fonts.FontWorkspace$saveSelectedStyles$3$1$font$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FontWorkspace$saveSelectedStyles$3$1$font$1.invokeSuspend$lambda$0(CoroutineContext.this);
            }
        }, 8, null);
    }
}
