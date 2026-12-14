package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.WorkbenchState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$openPdf$1", m455f = "TableOpenSheet.kt", m456i = {0, 0}, m457l = {Videoio.CAP_PROP_OPENNI2_SYNC}, m458m = "invokeSuspend", m459n = {"opened", "preview"}, m460s = {"L$0", "L$1"})
final class TableOpenSheetKt$TableOpenSheet$openPdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bitmap$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $checkpoint$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $fresh;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ MutableState<String> $pendingUri$delegate;
    final /* synthetic */ MutableState<Boolean> $picking$delegate;
    final /* synthetic */ MutableState<String> $range$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ MutableState<String> $selectedUri$delegate;
    final /* synthetic */ MutableState<RectF> $selection$delegate;
    final /* synthetic */ String $sheet;
    final /* synthetic */ MutableState<TablePdfSource> $source$delegate;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ String $value;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$openPdf$1(String str, boolean z, Context context, MutableIntState mutableIntState, MutableState<TablePdfSource> mutableState, MutableState<Bitmap> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<RectF> mutableState6, String str2, MutableState<Boolean> mutableState7, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState8, WorkbenchState workbenchState, MutableState<String> mutableState9, MutableState<Boolean> mutableState10, Continuation<? super TableOpenSheetKt$TableOpenSheet$openPdf$1> continuation) {
        super(2, continuation);
        this.$value = str;
        this.$fresh = z;
        this.$context = context;
        this.$page$delegate = mutableIntState;
        this.$source$delegate = mutableState;
        this.$bitmap$delegate = mutableState2;
        this.$selectedUri$delegate = mutableState3;
        this.$pendingUri$delegate = mutableState4;
        this.$range$delegate = mutableState5;
        this.$selection$delegate = mutableState6;
        this.$sheet = str2;
        this.$picking$delegate = mutableState7;
        this.$rememberRecovery$delegate = state;
        this.$checkpoint$delegate = mutableState8;
        this.$state = workbenchState;
        this.$status$delegate = mutableState9;
        this.$busy$delegate = mutableState10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$openPdf$1(this.$value, this.$fresh, this.$context, this.$page$delegate, this.$source$delegate, this.$bitmap$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$range$delegate, this.$selection$delegate, this.$sheet, this.$picking$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate, this.$state, this.$status$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$openPdf$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e2 A[Catch: all -> 0x001b, TryCatch #4 {all -> 0x001b, blocks: (B:6:0x0017, B:21:0x0064, B:23:0x0072, B:24:0x0075, B:26:0x00a5, B:27:0x00b1, B:38:0x00d9, B:40:0x00e2, B:41:0x00e7, B:44:0x0103, B:55:0x0124), top: B:64:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115 A[PHI: r14
      0x0115: PHI (r14v19 android.graphics.Bitmap) = (r14v15 android.graphics.Bitmap), (r14v29 android.graphics.Bitmap) binds: [B:49:0x0113, B:32:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Ref.ObjectRef objectRef;
        Exception exc;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        String message;
        TablePdfSource tablePdfSource;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Ref.ObjectRef objectRef4 = 1;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                try {
                    this.L$0 = objectRef5;
                    this.L$1 = objectRef6;
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new TableOpenSheetKt$TableOpenSheet$openPdf$1$index$1(this.$context, this.$value, this.$fresh, objectRef6, objectRef5, this.$page$delegate, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef6;
                    objectRef3 = objectRef5;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    exc = e2;
                    objectRef2 = objectRef6;
                    objectRef3 = objectRef5;
                    this.$pendingUri$delegate.setValue(null);
                    if (!this.$fresh) {
                        this.$selectedUri$delegate.setValue(null);
                    }
                    TableOpenSheetKt.TableOpenSheet$syncRecovery(this.$sheet, this.$picking$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate);
                    WorkbenchState workbenchState = this.$state;
                    MutableState<String> mutableState = this.$status$delegate;
                    message = exc.getMessage();
                    if (message == null) {
                        message = "打开失败，请重新选择PDF";
                    }
                    TableOpenSheetKt.TableOpenSheet$showError(workbenchState, mutableState, message);
                    tablePdfSource = (TablePdfSource) objectRef3.element;
                    if (tablePdfSource != null) {
                        tablePdfSource.close();
                    }
                    bitmap = (Bitmap) objectRef2.element;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectRef = objectRef6;
                    objectRef4 = objectRef5;
                    TablePdfSource tablePdfSource2 = (TablePdfSource) objectRef4.element;
                    if (tablePdfSource2 != null) {
                        tablePdfSource2.close();
                    }
                    Bitmap bitmap2 = (Bitmap) objectRef.element;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.L$1;
                objectRef3 = (Ref.ObjectRef) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    exc = e4;
                    this.$pendingUri$delegate.setValue(null);
                    if (!this.$fresh) {
                        this.$selectedUri$delegate.setValue(null);
                    }
                    TableOpenSheetKt.TableOpenSheet$syncRecovery(this.$sheet, this.$picking$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate);
                    WorkbenchState workbenchState2 = this.$state;
                    MutableState<String> mutableState2 = this.$status$delegate;
                    message = exc.getMessage();
                    if (message == null) {
                        message = "打开失败，请重新选择PDF";
                    }
                    TableOpenSheetKt.TableOpenSheet$showError(workbenchState2, mutableState2, message);
                    tablePdfSource = (TablePdfSource) objectRef3.element;
                    if (tablePdfSource != null) {
                        tablePdfSource.close();
                    }
                    bitmap = (Bitmap) objectRef2.element;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            int iIntValue = ((Number) obj).intValue();
            TablePdfSource tablePdfSourceTableOpenSheet$lambda$10 = TableOpenSheetKt.TableOpenSheet$lambda$10(this.$source$delegate);
            if (tablePdfSourceTableOpenSheet$lambda$10 != null) {
                tablePdfSourceTableOpenSheet$lambda$10.close();
            }
            this.$source$delegate.setValue((TablePdfSource) objectRef3.element);
            objectRef3.element = null;
            TableOpenSheetKt.TableOpenSheet$clearPreview(this.$bitmap$delegate);
            this.$bitmap$delegate.setValue((Bitmap) objectRef2.element);
            objectRef2.element = null;
            this.$page$delegate.setIntValue(iIntValue);
            this.$selectedUri$delegate.setValue(this.$value);
            this.$pendingUri$delegate.setValue(null);
            if (this.$fresh) {
                this.$range$delegate.setValue("");
                this.$selection$delegate.setValue(null);
            }
            TableOpenSheetKt.TableOpenSheet$syncRecovery(this.$sheet, this.$picking$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate);
            TablePdfSource tablePdfSource3 = (TablePdfSource) objectRef3.element;
            if (tablePdfSource3 != null) {
                tablePdfSource3.close();
            }
            bitmap = (Bitmap) objectRef2.element;
            if (bitmap != null) {
                bitmap.recycle();
            }
            TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            objectRef = i;
        }
    }
}
