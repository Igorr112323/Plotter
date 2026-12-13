package com.example.xie.workbench;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.runtime.MutableState;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: FontSelectionSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1", m455f = "FontSelectionSheet.kt", m456i = {0, 1, 2, 2}, m457l = {Imgproc.COLOR_COLORCVT_MAX, Imgproc.COLOR_COLORCVT_MAX, 157}, m458m = "invokeSuspend", m459n = {"index", "index", "field", "index"}, m460s = {"I$0", "I$0", "L$0", "I$0"})
final class FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $compact;
    final /* synthetic */ LazyListState $compactListState;
    final /* synthetic */ Map<String, FocusRequester> $focusRequesters;
    final /* synthetic */ Map.Entry<String, FontRowErrors> $invalid;
    final /* synthetic */ MutableState<List<FontSelectionRow>> $rows$delegate;
    final /* synthetic */ LazyListState $selectedListState;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1(boolean z, LazyListState lazyListState, LazyListState lazyListState2, Map.Entry<String, FontRowErrors> entry, Map<String, FocusRequester> map, MutableState<List<FontSelectionRow>> mutableState, Continuation<? super FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1> continuation) {
        super(2, continuation);
        this.$compact = z;
        this.$compactListState = lazyListState;
        this.$selectedListState = lazyListState2;
        this.$invalid = entry;
        this.$focusRequesters = map;
        this.$rows$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1(this.$compact, this.$compactListState, this.$selectedListState, this.$invalid, this.$focusRequesters, this.$rows$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d8  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (androidx.compose.foundation.lazy.LazyListState.scrollToItem$default(r14.$compactListState, r7 + 1, 0, r14, 2, null) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        if (androidx.compose.foundation.lazy.LazyListState.scrollToItem$default(r14.$selectedListState, r7, 0, r14, 2, null) == r0) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontSelectionSheetKt$FontSelectionSheet$2$1$1$confirm$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
