package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.JobKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: PhotoImages.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0000\u001a8\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0080@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, m444d2 = {"loadPhoto", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "source", "Lcom/example/xie/workbench/fonts/PhotoSource;", "maxSize", "", "recognizePhotos", "", "sources", "", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class PhotoImagesKt {
    public static /* synthetic */ Bitmap loadPhoto$default(Context context, PhotoSource photoSource, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Videoio.CAP_OBSENSOR;
        }
        return loadPhoto(context, photoSource, i);
    }

    public static final Bitmap loadPhoto(Context context, PhotoSource source, final int i) throws Exception {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), source.getUri()), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.example.xie.workbench.fonts.PhotoImagesKt$$ExternalSyntheticLambda0
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                PhotoImagesKt.loadPhoto$lambda$0(i, imageDecoder, imageInfo, source2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(...)");
        if (bitmapDecodeBitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            bitmap = bitmapDecodeBitmap;
        } else {
            Bitmap bitmapCopy = bitmapDecodeBitmap.copy(Bitmap.Config.ARGB_8888, false);
            bitmapDecodeBitmap.recycle();
            bitmap = bitmapCopy;
        }
        if (source.getRotation() % 360 == 0) {
            Intrinsics.checkNotNull(bitmap);
            return bitmap;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postRotate(source.getRotation());
            Unit unit = Unit.INSTANCE;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                bitmap.recycle();
            }
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            bitmap.recycle();
            throw e;
        }
    }

    static final void loadPhoto$lambda$0(int i, ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        float fCoerceAtMost = RangesKt.coerceAtMost(i / Math.max(info.getSize().getWidth(), info.getSize().getHeight()), 1.0f);
        decoder.setTargetSize(Math.max(1, MathKt.roundToInt(info.getSize().getWidth() * fCoerceAtMost)), Math.max(1, MathKt.roundToInt(info.getSize().getHeight() * fCoerceAtMost)));
    }

    public static final Object recognizePhotos(Context context, List<PhotoSource> list, Function1<? super Integer, Unit> function1, Continuation<? super String> continuation) {
        TextRecognizer client = TextRecognition.getClient(new ChineseTextRecognizerOptions.Builder().build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        try {
            List<PhotoSource> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JobKt.ensureActive(continuation.get$context());
                function1.invoke(Boxing.boxInt(i2));
                Bitmap bitmapLoadPhoto$default = loadPhoto$default(context, (PhotoSource) obj, 0, 4, null);
                try {
                    String text = ((Text) Tasks.await(client.process(InputImage.fromBitmap(bitmapLoadPhoto$default, 0)))).getText();
                    bitmapLoadPhoto$default.recycle();
                    arrayList.add(text);
                    i = i2;
                } catch (Throwable th) {
                    bitmapLoadPhoto$default.recycle();
                    throw th;
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
            JobKt.ensureActive(continuation.get$context());
            client.close();
            return strJoinToString$default;
        } catch (Throwable th2) {
            client.close();
            throw th2;
        }
    }
}
