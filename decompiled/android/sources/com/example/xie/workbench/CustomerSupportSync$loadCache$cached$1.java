package com.example.xie.workbench;

import android.util.AtomicFile;
import com.example.xie.workbench.CustomerSupportSync;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* compiled from: CustomerSupportSync.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/CustomerSupportArticle;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.CustomerSupportSync$loadCache$cached$1", m455f = "CustomerSupportSync.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class CustomerSupportSync$loadCache$cached$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CustomerSupportArticle>>, Object> {
    int label;
    final /* synthetic */ CustomerSupportSync this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomerSupportSync$loadCache$cached$1(CustomerSupportSync customerSupportSync, Continuation<? super CustomerSupportSync$loadCache$cached$1> continuation) {
        super(2, continuation);
        this.this$0 = customerSupportSync;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomerSupportSync$loadCache$cached$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CustomerSupportArticle>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<CustomerSupportArticle>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CustomerSupportArticle>> continuation) {
        return ((CustomerSupportSync$loadCache$cached$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicFile atomicFile;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                atomicFile = this.this$0.file;
                FileInputStream openRead = atomicFile.openRead();
                try {
                    FileInputStream fileInputStream = openRead;
                    byte[] bArr = new byte[8192];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read >= 0) {
                            if (byteArrayOutputStream.size() + read > 8388608) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            CustomerSupportSync.Companion companion = CustomerSupportSync.INSTANCE;
                            Intrinsics.checkNotNull(byteArray);
                            List<CustomerSupportArticle> decode = companion.decode(new JSONObject(new String(byteArray, Charsets.UTF_8)));
                            CloseableKt.closeFinally(openRead, null);
                            return decode;
                        }
                    }
                } finally {
                }
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                return null;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
