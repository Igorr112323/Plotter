package com.example.xie.workbench.table;

import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.auth.AuthenticationState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$choosePdf$1", m455f = "TableOpenSheet.kt", m456i = {}, m457l = {Imgproc.COLOR_BGR2YUV_YVYU}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class TableOpenSheetKt$TableOpenSheet$choosePdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $checkpoint$delegate;
    final /* synthetic */ MutableState<String> $pendingUri$delegate;
    final /* synthetic */ ManagedActivityResultLauncher<String[], Uri> $picker;
    final /* synthetic */ MutableState<Boolean> $picking$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ MutableState<String> $selectedUri$delegate;
    final /* synthetic */ String $sheet;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$choosePdf$1(WorkbenchState workbenchState, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, MutableState<String> mutableState, MutableState<Boolean> mutableState2, String str, MutableState<String> mutableState3, MutableState<String> mutableState4, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, Continuation<? super TableOpenSheetKt$TableOpenSheet$choosePdf$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$picker = managedActivityResultLauncher;
        this.$checkpoint$delegate = mutableState;
        this.$picking$delegate = mutableState2;
        this.$sheet = str;
        this.$selectedUri$delegate = mutableState3;
        this.$pendingUri$delegate = mutableState4;
        this.$rememberRecovery$delegate = state;
        this.$status$delegate = mutableState5;
        this.$busy$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$choosePdf$1(this.$state, this.$picker, this.$checkpoint$delegate, this.$picking$delegate, this.$sheet, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$status$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$choosePdf$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<String> mutableState;
        String str;
        MutableState<String> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutableState = this.$checkpoint$delegate;
                    AuthenticationState authentication = this.$state.getAuthentication();
                    if (authentication != null) {
                        this.L$0 = mutableState;
                        this.label = 1;
                        Object objSavePdfPickerSession$app = authentication.savePdfPickerSession$app(this);
                        if (objSavePdfPickerSession$app == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState2 = mutableState;
                        obj = objSavePdfPickerSession$app;
                    } else {
                        str = null;
                    }
                    mutableState.setValue(str);
                    TableOpenSheetKt.TableOpenSheet$lambda$23(this.$picking$delegate, true);
                    TableOpenSheetKt.TableOpenSheet$syncRecovery(this.$sheet, this.$picking$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate);
                    this.$state.getSessionLog().record("表格导入", "打开PDF文件选择器");
                    this.$picker.launch(new String[]{"application/pdf"});
                    TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure(obj);
                MutableState<String> mutableState3 = mutableState2;
                str = (String) obj;
                mutableState = mutableState3;
                mutableState.setValue(str);
                TableOpenSheetKt.TableOpenSheet$lambda$23(this.$picking$delegate, true);
                TableOpenSheetKt.TableOpenSheet$syncRecovery(this.$sheet, this.$picking$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate);
                this.$state.getSessionLog().record("表格导入", "打开PDF文件选择器");
                this.$picker.launch(new String[]{"application/pdf"});
            } catch (CancellationException e) {
                throw e;
            } catch (RuntimeException unused) {
                TableOpenSheetKt.TableOpenSheet$lambda$23(this.$picking$delegate, false);
                TableOpenSheetKt.TableOpenSheet$syncRecovery(this.$sheet, this.$picking$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate);
                TableOpenSheetKt.TableOpenSheet$showError(this.$state, this.$status$delegate, "无法打开文件选择器，请重试");
            }
            TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
            throw th;
        }
    }
}
