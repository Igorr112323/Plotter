package com.example.xie.workbench.fonts;

import com.example.xie.workbench.fonts.ComponentComposer;
import com.example.xie.workbench.fonts.FontWorkspace;
import com.example.xie.workbench.fonts.HandwritingStyle;
import com.example.xie.workbench.writing.GfontWriter;
import com.example.xie.workbench.writing.PenStroke;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p010io.FilesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, m457l = {906, 912, 914, 918, 922, 923, 925, 935}, m458m = "invokeSuspend", m459n = {"$this$launch", "task", "scratch", "fonts", "missing", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "index", "$i$a$-repeat-FontWorkspace$generateStyles$2$2", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "result", "name", "file", "index", "$i$a$-repeat-FontWorkspace$generateStyles$2$2", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "name", "file", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "match", "index", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "match", "result", "index", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "match", "result", "name", "file", "index", "$this$launch", "task", "scratch", "fonts", "missing", "matches", "candidates", "results", "signatures", "records", "createdAt"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$14", "L$15", "L$16", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "L$12", "L$13", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$generateStyles$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chars;
    final /* synthetic */ boolean $component;
    final /* synthetic */ Map<String, List<PenStroke>> $components;
    final /* synthetic */ int $count;
    final /* synthetic */ AiCaptureMethod $method;
    final /* synthetic */ List<String> $names;
    final /* synthetic */ Map<Character, List<PenStroke>> $originals;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f268$p;
    final /* synthetic */ Map<Character, List<PenStroke>> $reliable;
    final /* synthetic */ List<String> $resultNames;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FontWorkspace$generateStyles$2(FontWorkspace fontWorkspace, String str, boolean z, int i, List<String> list, Map<Character, ? extends List<PenStroke>> map, Map<Character, ? extends List<PenStroke>> map2, List<String> list2, Map<String, ? extends List<PenStroke>> map3, GlyphProject glyphProject, AiCaptureMethod aiCaptureMethod, Continuation<? super FontWorkspace$generateStyles$2> continuation) {
        super(2, continuation);
        this.this$0 = fontWorkspace;
        this.$chars = str;
        this.$component = z;
        this.$count = i;
        this.$resultNames = list;
        this.$originals = map;
        this.$reliable = map2;
        this.$names = list2;
        this.$components = map3;
        this.f268$p = glyphProject;
        this.$method = aiCaptureMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontWorkspace$generateStyles$2 fontWorkspace$generateStyles$2 = new FontWorkspace$generateStyles$2(this.this$0, this.$chars, this.$component, this.$count, this.$resultNames, this.$originals, this.$reliable, this.$names, this.$components, this.f268$p, this.$method, continuation);
        fontWorkspace$generateStyles$2.L$0 = obj;
        return fontWorkspace$generateStyles$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$generateStyles$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x029e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:296:0x029e */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0ae7 A[LOOP:3: B:108:0x0ae5->B:109:0x0ae7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0a02 A[Catch: all -> 0x0044, Exception -> 0x0047, TryCatch #19 {all -> 0x0044, blocks: (B:9:0x003f, B:10:0x09f4, B:12:0x0a02, B:13:0x0a2a, B:26:0x0a86, B:28:0x0a8a, B:31:0x0a91, B:34:0x0a9c, B:35:0x0aa2, B:43:0x0aa6), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0a43 A[LOOP:0: B:18:0x0a41->B:19:0x0a43, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0578 A[Catch: all -> 0x05f0, Exception -> 0x05f2, TryCatch #6 {Exception -> 0x05f2, blocks: (B:161:0x052d, B:164:0x059b, B:207:0x0578), top: B:160:0x052d }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x036f A[Catch: all -> 0x0a80, Exception -> 0x0a83, TryCatch #17 {all -> 0x0a80, blocks: (B:49:0x0863, B:52:0x08ef, B:54:0x08f7, B:55:0x091a, B:57:0x0920, B:59:0x0981, B:63:0x0a4b, B:64:0x0a72, B:150:0x0690, B:230:0x034d, B:232:0x0358, B:233:0x0369, B:235:0x036f, B:238:0x0380, B:243:0x0384, B:245:0x038a, B:247:0x038f, B:250:0x0396, B:251:0x03bd, B:252:0x03be, B:254:0x03cf, B:257:0x0626, B:259:0x062f, B:264:0x06d0, B:271:0x02d2, B:273:0x02fa, B:275:0x030a, B:277:0x030d, B:280:0x0310, B:282:0x031a, B:285:0x0324, B:289:0x0353), top: B:270:0x02d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x038a A[Catch: all -> 0x0a80, Exception -> 0x0a83, TryCatch #17 {all -> 0x0a80, blocks: (B:49:0x0863, B:52:0x08ef, B:54:0x08f7, B:55:0x091a, B:57:0x0920, B:59:0x0981, B:63:0x0a4b, B:64:0x0a72, B:150:0x0690, B:230:0x034d, B:232:0x0358, B:233:0x0369, B:235:0x036f, B:238:0x0380, B:243:0x0384, B:245:0x038a, B:247:0x038f, B:250:0x0396, B:251:0x03bd, B:252:0x03be, B:254:0x03cf, B:257:0x0626, B:259:0x062f, B:264:0x06d0, B:271:0x02d2, B:273:0x02fa, B:275:0x030a, B:277:0x030d, B:280:0x0310, B:282:0x031a, B:285:0x0324, B:289:0x0353), top: B:270:0x02d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03cf A[Catch: all -> 0x0a80, Exception -> 0x0a83, TRY_LEAVE, TryCatch #17 {all -> 0x0a80, blocks: (B:49:0x0863, B:52:0x08ef, B:54:0x08f7, B:55:0x091a, B:57:0x0920, B:59:0x0981, B:63:0x0a4b, B:64:0x0a72, B:150:0x0690, B:230:0x034d, B:232:0x0358, B:233:0x0369, B:235:0x036f, B:238:0x0380, B:243:0x0384, B:245:0x038a, B:247:0x038f, B:250:0x0396, B:251:0x03bd, B:252:0x03be, B:254:0x03cf, B:257:0x0626, B:259:0x062f, B:264:0x06d0, B:271:0x02d2, B:273:0x02fa, B:275:0x030a, B:277:0x030d, B:280:0x0310, B:282:0x031a, B:285:0x0324, B:289:0x0353), top: B:270:0x02d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0a8a A[Catch: all -> 0x0044, TryCatch #19 {all -> 0x0044, blocks: (B:9:0x003f, B:10:0x09f4, B:12:0x0a02, B:13:0x0a2a, B:26:0x0a86, B:28:0x0a8a, B:31:0x0a91, B:34:0x0a9c, B:35:0x0aa2, B:43:0x0aa6), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0a99  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0ab2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0ab9 A[LOOP:1: B:40:0x0ab7->B:41:0x0ab9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x08f7 A[Catch: all -> 0x0a80, Exception -> 0x0a83, TryCatch #17 {all -> 0x0a80, blocks: (B:49:0x0863, B:52:0x08ef, B:54:0x08f7, B:55:0x091a, B:57:0x0920, B:59:0x0981, B:63:0x0a4b, B:64:0x0a72, B:150:0x0690, B:230:0x034d, B:232:0x0358, B:233:0x0369, B:235:0x036f, B:238:0x0380, B:243:0x0384, B:245:0x038a, B:247:0x038f, B:250:0x0396, B:251:0x03bd, B:252:0x03be, B:254:0x03cf, B:257:0x0626, B:259:0x062f, B:264:0x06d0, B:271:0x02d2, B:273:0x02fa, B:275:0x030a, B:277:0x030d, B:280:0x0310, B:282:0x031a, B:285:0x0324, B:289:0x0353), top: B:270:0x02d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0a4b A[Catch: all -> 0x0a80, Exception -> 0x0a83, TRY_ENTER, TryCatch #17 {all -> 0x0a80, blocks: (B:49:0x0863, B:52:0x08ef, B:54:0x08f7, B:55:0x091a, B:57:0x0920, B:59:0x0981, B:63:0x0a4b, B:64:0x0a72, B:150:0x0690, B:230:0x034d, B:232:0x0358, B:233:0x0369, B:235:0x036f, B:238:0x0380, B:243:0x0384, B:245:0x038a, B:247:0x038f, B:250:0x0396, B:251:0x03bd, B:252:0x03be, B:254:0x03cf, B:257:0x0626, B:259:0x062f, B:264:0x06d0, B:271:0x02d2, B:273:0x02fa, B:275:0x030a, B:277:0x030d, B:280:0x0310, B:282:0x031a, B:285:0x0324, B:289:0x0353), top: B:270:0x02d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x06e7 A[Catch: all -> 0x0a73, Exception -> 0x0a78, TRY_LEAVE, TryCatch #0 {Exception -> 0x0a78, blocks: (B:67:0x06e1, B:69:0x06e7), top: B:66:0x06e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x07e1 A[Catch: all -> 0x0132, Exception -> 0x08ce, TRY_LEAVE, TryCatch #10 {all -> 0x0132, blocks: (B:78:0x0786, B:82:0x07db, B:84:0x07e1, B:87:0x0824, B:143:0x0123), top: B:142:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x0517 -> B:153:0x052d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0855 -> B:46:0x0863). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x08bc -> B:63:0x06e1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r51) {
        /*
            Method dump skipped, instructions count: 2844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$3$lambda$2(CoroutineContext coroutineContext, FontWorkspace fontWorkspace, int i, int i2) {
        JobKt.ensureActive(coroutineContext);
        fontWorkspace.setGenerationProgress(i2 == 0 ? 0 : (i * 30) / i2);
        return Unit.INSTANCE;
    }

    static final ComponentComposer.Result invokeSuspend$lambda$9$lambda$7(final FontWorkspace fontWorkspace, Map map, String str, final int i, final CoroutineContext coroutineContext, final int i2) {
        ComponentComposer composer;
        composer = fontWorkspace.getComposer();
        return composer.generate(map, str, i, new Function2() { // from class: com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FontWorkspace$generateStyles$2.invokeSuspend$lambda$9$lambda$7$lambda$6(CoroutineContext.this, fontWorkspace, i, i2, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
    }

    static final Unit invokeSuspend$lambda$9$lambda$7$lambda$6(CoroutineContext coroutineContext, FontWorkspace fontWorkspace, int i, int i2, int i3, int i4) {
        JobKt.ensureActive(coroutineContext);
        fontWorkspace.setGenerationProgress(((i * 90) / i2) + (((i3 * 90) / i2) / Math.max(1, i4)));
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$9$lambda$8(File file, String str, GlyphProject glyphProject, ComponentComposer.Result result) {
        FilesKt.writeBytes(file, GfontWriter.encode$default(GfontWriter.INSTANCE, str, glyphProject.getAuthor(), result.getGlyphs(), null, 8, null));
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$10(File file, String str, GlyphProject glyphProject, Map map) {
        FilesKt.writeBytes(file, GfontWriter.encode$default(GfontWriter.INSTANCE, str, glyphProject.getAuthor(), map, null, 8, null));
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$12$lambda$11(CoroutineContext coroutineContext, FontWorkspace fontWorkspace, int i, int i2, int i3, int i4) {
        JobKt.ensureActive(coroutineContext);
        fontWorkspace.setGenerationProgress(((i * 60) / i2) + 30 + (i4 == 0 ? 0 : ((i3 * 60) / i2) / i4));
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$14(File file, String str, GlyphProject glyphProject, HandwritingStyle.Result result) {
        FilesKt.writeBytes(file, GfontWriter.encode$default(GfontWriter.INSTANCE, str, glyphProject.getAuthor(), result.getGlyphs(), null, 8, null));
        return Unit.INSTANCE;
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2$7", m455f = "FontWorkspace.kt", m456i = {}, m457l = {936}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$generateStyles$2$7 */
    static final class C13167 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiCaptureMethod $method;

        /* renamed from: $p */
        final /* synthetic */ GlyphProject f269$p;
        final /* synthetic */ List<FontWorkspace.GeneratedStyle> $records;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13167(FontWorkspace fontWorkspace, List<FontWorkspace.GeneratedStyle> list, GlyphProject glyphProject, AiCaptureMethod aiCaptureMethod, Continuation<? super C13167> continuation) {
            super(2, continuation);
            this.this$0 = fontWorkspace;
            this.$records = list;
            this.f269$p = glyphProject;
            this.$method = aiCaptureMethod;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13167(this.this$0, this.$records, this.f269$p, this.$method, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13167) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$generateStyles$2$7$next$1(this.this$0, this.$records, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.closeStylePreview();
            this.this$0.setGeneratedStyles((List) obj);
            this.this$0.setSelectedStyles(CollectionsKt.toSet(CollectionsKt.getIndices(this.$records)));
            FontWorkspace fontWorkspace = this.this$0;
            String id = this.f269$p.getId();
            AiCaptureMethod aiCaptureMethod = this.$method;
            List<FontWorkspace.GeneratedStyle> list = this.$records;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FontWorkspace.GeneratedStyle) it.next()).getId());
            }
            fontWorkspace.setResultsView(new FontWorkspace.ResultsView(id, aiCaptureMethod, CollectionsKt.toSet(arrayList)));
            return Unit.INSTANCE;
        }
    }
}
