package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.MutableIntState;
import com.example.xie.workbench.table.TablePdfSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1", m455f = "TableOpenSheet.kt", m456i = {0}, m457l = {111}, m458m = "invokeSuspend", m459n = {"$this$withContext"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $fresh;
    final /* synthetic */ Ref.ObjectRef<TablePdfSource> $opened;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $preview;
    final /* synthetic */ String $value;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1(Context context, String str, boolean z, Ref.ObjectRef<Bitmap> objectRef, Ref.ObjectRef<TablePdfSource> objectRef2, MutableIntState mutableIntState, Continuation<? super TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$value = str;
        this.$fresh = z;
        this.$preview = objectRef;
        this.$opened = objectRef2;
        this.$page$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1 tableOpenSheetKt$TableOpenSheet$openPdf$1$index$1 = new TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1(this.$context, this.$value, this.$fresh, this.$preview, this.$opened, this.$page$delegate, continuation);
        tableOpenSheetKt$TableOpenSheet$openPdf$1$index$1.L$0 = obj;
        return tableOpenSheetKt$TableOpenSheet$openPdf$1$index$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [T, com.example.xie.workbench.table.TablePdfSource] */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, android.graphics.Bitmap] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int TableOpenSheet$lambda$18;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TablePdfSource.Companion companion = TablePdfSource.INSTANCE;
            Context context = this.$context;
            Uri parse = Uri.parse(this.$value);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = companion.open(context, parse, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ?? r7 = (TablePdfSource) obj;
        this.$opened.element = r7;
        int i2 = 0;
        if (!this.$fresh) {
            TableOpenSheet$lambda$18 = TableOpenSheetKt.TableOpenSheet$lambda$18(this.$page$delegate);
            i2 = RangesKt.coerceIn(TableOpenSheet$lambda$18, 0, r7.getPageCount() - 1);
        }
        CoroutineScopeKt.ensureActive(coroutineScope);
        this.$preview.element = r7.render(i2);
        return Boxing.boxInt(i2);
    }
}
