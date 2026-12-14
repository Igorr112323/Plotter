package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p010io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FontManagerScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1", m455f = "FontManagerScreen.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1(Context context, Uri uri, Continuation<? super FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1(this.$context, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(this.$uri);
        try {
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                throw new IllegalArgumentException("无法读取背景图片".toString());
            }
            while (Math.max(options.outWidth, options.outHeight) / i > 1600) {
                i *= 2;
            }
            InputStream inputStreamOpenInputStream2 = this.$context.getContentResolver().openInputStream(this.$uri);
            try {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i;
                Unit unit = Unit.INSTANCE;
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                CloseableKt.closeFinally(inputStreamOpenInputStream2, null);
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
                throw new IllegalStateException("背景图片打开失败".toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpenInputStream2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(inputStreamOpenInputStream, th3);
                throw th4;
            }
        }
    }
}
