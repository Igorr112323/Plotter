package com.example.xie.workbench.fonts;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.opencv.videoio.Videoio;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$complete$1$3", m455f = "FontWorkspace.kt", m456i = {}, m457l = {Videoio.CAP_PROP_XI_WB_KR}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$complete$1$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $active;

    /* renamed from: $c */
    final /* synthetic */ char f264$c;
    final /* synthetic */ String $chars;
    final /* synthetic */ List<GlyphProject> $current;
    final /* synthetic */ GlyphProject $draft;
    final /* synthetic */ String $draftKey;
    final /* synthetic */ boolean $formula;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f265$p;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$complete$1$3(FontWorkspace fontWorkspace, List<GlyphProject> list, String str, String str2, char c, boolean z, GlyphProject glyphProject, GlyphProject glyphProject2, String str3, Continuation<? super FontWorkspace$complete$1$3> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
        this.$current = list;
        this.$draftKey = str;
        this.$chars = str2;
        this.f264$c = c;
        this.$formula = z;
        this.f265$p = glyphProject;
        this.$draft = glyphProject2;
        this.$active = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$complete$1$3(this.this$0, this.$current, this.$draftKey, this.$chars, this.f264$c, this.$formula, this.f265$p, this.$draft, this.$active, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$complete$1$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        Object obj2;
        SnapshotStateMap snapshotStateMap;
        Map map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new FontWorkspace$complete$1$3$next$1(this.$formula, this.$draft, this.this$0, this.$current, this.$active, this.f265$p, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        GlyphProject glyphProject = (GlyphProject) obj;
        FontWorkspace fontWorkspace = this.this$0;
        List<GlyphProject> list = this.$current;
        GlyphProject glyphProject2 = this.f265$p;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GlyphProject glyphProject3 : list) {
            if (Intrinsics.areEqual(glyphProject3.getId(), glyphProject2.getId())) {
                glyphProject3 = glyphProject;
            }
            arrayList.add(glyphProject3);
        }
        fontWorkspace.setProjects(arrayList);
        String str = this.$draftKey;
        if (str != null) {
            FontWorkspace fontWorkspace2 = this.this$0;
            snapshotStateMap = fontWorkspace2.drafts;
            snapshotStateMap.remove(str);
            map = fontWorkspace2.history;
        }
        function0 = this.this$0.onChanged;
        function0.invoke();
        final int indexOf$default = StringsKt.indexOf$default((CharSequence) this.$chars, this.f264$c, 0, false, 6, (Object) null);
        Sequence asSequence = CollectionsKt.asSequence(new IntRange(1, this.$chars.length()));
        final String str2 = this.$chars;
        Iterator it = SequencesKt.map(asSequence, new Function1() { // from class: com.example.xie.workbench.fonts.FontWorkspace$complete$1$3$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                char charAt;
                charAt = r0.charAt((indexOf$default + ((Integer) obj3).intValue()) % str2.length());
                return Character.valueOf(charAt);
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (!glyphProject.getGlyphs().containsKey(Boxing.boxChar(((Character) obj2).charValue()))) {
                break;
            }
        }
        Character ch = (Character) obj2;
        if (ch != null) {
            GlyphProject project = this.this$0.project(this.$formula);
            if (Intrinsics.areEqual(project != null ? project.getId() : null, this.f265$p.getId()) && this.this$0.character(this.$formula) == this.f264$c) {
                this.this$0.selectCharacter(this.$formula, ch.charValue());
            }
        }
        this.this$0.setStatus(ch == null ? "当前字库已全部录入" : "已保存 " + this.f264$c);
        return Unit.INSTANCE;
    }
}
