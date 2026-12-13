package com.example.xie.workbench.fonts;

import android.content.Context;
import android.net.Uri;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.InputStream;
import java.io.OutputStream;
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
import kotlin.p010io.ByteStreamsKt;
import kotlin.p010io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPanels.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1", m455f = "PhotoPanels.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1(Context context, Uri uri, Continuation<? super PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1(this.$context, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((PhotoPanelsKt$PaperTemplatePanel$download$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OutputStream open = this.$context.getAssets().open("fonts/paper-capture-template.pdf");
        Context context = this.$context;
        try {
            InputStream inputStream = open;
            open = context.getContentResolver().openOutputStream(this.$uri, OperatorName.SET_LINE_WIDTH);
            try {
                OutputStream outputStream = open;
                if (outputStream == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                Intrinsics.checkNotNull(inputStream);
                long copyTo$default = ByteStreamsKt.copyTo$default(inputStream, outputStream, 0, 2, null);
                CloseableKt.closeFinally(open, null);
                Long boxLong = Boxing.boxLong(copyTo$default);
                CloseableKt.closeFinally(open, null);
                return boxLong;
            } finally {
            }
        } finally {
        }
    }
}
