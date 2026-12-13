package com.example.xie.workbench.fonts;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 1, 1, 1, 1}, m457l = {210, 214}, m458m = "invokeSuspend", m459n = {"$this$launch", "extracted", "success", "$this$launch", "extracted", TextBundle.TEXT_ENTRY, "success"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$processPhotos$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onReady;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f277$p;
    final /* synthetic */ boolean $recognize;
    final /* synthetic */ List<PhotoSource> $sources;
    final /* synthetic */ boolean $template;
    final /* synthetic */ List<Uri> $templateUris;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FontWorkspace$processPhotos$2(boolean z, FontWorkspace fontWorkspace, GlyphProject glyphProject, boolean z2, Function0<Unit> function0, List<PhotoSource> list, List<? extends Uri> list2, Continuation<? super FontWorkspace$processPhotos$2> continuation) {
        super(2, continuation);
        this.$recognize = z;
        this.this$0 = fontWorkspace;
        this.f277$p = glyphProject;
        this.$template = z2;
        this.$onReady = function0;
        this.$sources = list;
        this.$templateUris = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontWorkspace$processPhotos$2 fontWorkspace$processPhotos$2 = new FontWorkspace$processPhotos$2(this.$recognize, this.this$0, this.f277$p, this.$template, this.$onReady, this.$sources, this.$templateUris, continuation);
        fontWorkspace$processPhotos$2.L$0 = obj;
        return fontWorkspace$processPhotos$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$processPhotos$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:2|(11:(1:(7:6|7|8|9|(2:13|(10:21|22|(1:24)(1:36)|25|(2:28|26)|29|30|(1:32)|33|34))|37|38)(2:54|55))(4:56|57|58|59)|41|42|(1:44)(3:50|(1:52)|53)|45|(2:48|46)|49|30|(0)|33|34)(4:91|92|93|(3:95|(1:97)|68)(6:99|64|65|66|(5:69|9|(3:11|13|(13:15|17|19|21|22|(0)(0)|25|(1:26)|29|30|(0)|33|34))|37|38)|68))|60|61|(6:63|64|65|66|(0)|68)(2:82|83)) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x009c, code lost:
    
        r6 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0163 A[Catch: Exception -> 0x0025, all -> 0x0198, TRY_ENTER, TryCatch #3 {all -> 0x0198, blocks: (B:8:0x0020, B:9:0x00d6, B:11:0x00e1, B:13:0x00e9, B:15:0x00f9, B:17:0x0107, B:19:0x0115, B:21:0x0123, B:24:0x0163, B:36:0x0167, B:37:0x0184, B:38:0x0190, B:41:0x019c, B:44:0x01a2, B:50:0x01a9, B:53:0x01b2, B:61:0x007a, B:63:0x0088, B:82:0x008e, B:83:0x009a, B:93:0x0052, B:95:0x0056), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0176 A[LOOP:0: B:26:0x0170->B:28:0x0176, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0167 A[Catch: Exception -> 0x0025, all -> 0x0198, TRY_LEAVE, TryCatch #3 {all -> 0x0198, blocks: (B:8:0x0020, B:9:0x00d6, B:11:0x00e1, B:13:0x00e9, B:15:0x00f9, B:17:0x0107, B:19:0x0115, B:21:0x0123, B:24:0x0163, B:36:0x0167, B:37:0x0184, B:38:0x0190, B:41:0x019c, B:44:0x01a2, B:50:0x01a9, B:53:0x01b2, B:61:0x007a, B:63:0x0088, B:82:0x008e, B:83:0x009a, B:93:0x0052, B:95:0x0056), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f9 A[LOOP:2: B:76:0x01f3->B:78:0x01f9, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2$2", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$processPhotos$2$2 */
    static final class C13232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PhotoSample> $extracted;
        final /* synthetic */ List<PhotoSource> $sources;
        final /* synthetic */ List<Uri> $templateUris;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C13232(FontWorkspace fontWorkspace, List<? extends Uri> list, List<PhotoSample> list2, List<PhotoSource> list3, String str, Continuation<? super C13232> continuation) {
            super(2, continuation);
            this.this$0 = fontWorkspace;
            this.$templateUris = list;
            this.$extracted = list2;
            this.$sources = list3;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13232 c13232 = new C13232(this.this$0, this.$templateUris, this.$extracted, this.$sources, this.$text, continuation);
            c13232.L$0 = obj;
            return c13232;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Context context;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            context = this.this$0.context;
            PhotoSampler photoSampler = new PhotoSampler(context);
            List<Uri> list = this.$templateUris;
            if (list != null) {
                FontWorkspace fontWorkspace = this.this$0;
                List<PhotoSample> list2 = this.$extracted;
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Uri uri = (Uri) obj2;
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    fontWorkspace.setStatus("正在提取第 " + i2 + " / 5 页…");
                    try {
                        CollectionsKt.addAll(list2, photoSampler.template(uri, i));
                        fontWorkspace.setTemplateProgress(i2);
                        i = i2;
                    } catch (Exception e) {
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        throw new IllegalArgumentException("第" + i2 + "页：" + e.getMessage(), e);
                    }
                }
            } else {
                List<PhotoSample> list3 = this.$extracted;
                List<PhotoSource> list4 = this.$sources;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PhotoSource) it.next()).getUri());
                }
                ArrayList arrayList2 = arrayList;
                String str = this.$text;
                List<PhotoSource> list5 = this.$sources;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                Iterator<T> it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Boxing.boxInt(((PhotoSource) it2.next()).getRotation()));
                }
                CollectionsKt.addAll(list3, photoSampler.article(arrayList2, str, arrayList3));
            }
            return Unit.INSTANCE;
        }
    }
}
