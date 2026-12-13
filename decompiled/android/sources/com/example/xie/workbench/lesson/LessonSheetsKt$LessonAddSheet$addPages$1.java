package com.example.xie.workbench.lesson;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import java.util.Collection;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: LessonSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$addPages$1", m455f = "LessonSheets.kt", m456i = {0}, m457l = {Imgproc.COLOR_YUV2RGBA_NV12}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
final class LessonSheetsKt$LessonAddSheet$addPages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $append;
    final /* synthetic */ MutableState<String> $captureName$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ float[] $crop;
    final /* synthetic */ MutableState<Boolean> $editingScan$delegate;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ boolean $recognize;
    final /* synthetic */ Function1<Boolean, Unit> $rememberImportSheet;
    final /* synthetic */ int $requestFirst;
    final /* synthetic */ Float $requestHeight;
    final /* synthetic */ int $requestLast;
    final /* synthetic */ int $requestRotation;
    final /* synthetic */ Float $requestWidth;
    final /* synthetic */ MutableState<float[]> $scanCorners$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ String $source;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LessonSheetsKt$LessonAddSheet$addPages$1(float[] fArr, boolean z, WorkbenchState workbenchState, Function1<? super Boolean, Unit> function1, MutableState<String> mutableState, Context context, String str, Float f, Float f2, int i, int i2, int i3, CoroutineScope coroutineScope, boolean z2, MutableState<String> mutableState2, MutableState<float[]> mutableState3, MutableState<Boolean> mutableState4, MutableState<Job> mutableState5, Continuation<? super LessonSheetsKt$LessonAddSheet$addPages$1> continuation) {
        super(2, continuation);
        this.$crop = fArr;
        this.$recognize = z;
        this.$state = workbenchState;
        this.$rememberImportSheet = function1;
        this.$status$delegate = mutableState;
        this.$context = context;
        this.$source = str;
        this.$requestWidth = f;
        this.$requestHeight = f2;
        this.$requestRotation = i;
        this.$requestFirst = i2;
        this.$requestLast = i3;
        this.$scope = coroutineScope;
        this.$append = z2;
        this.$captureName$delegate = mutableState2;
        this.$scanCorners$delegate = mutableState3;
        this.$editingScan$delegate = mutableState4;
        this.$job$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonSheetsKt$LessonAddSheet$addPages$1 lessonSheetsKt$LessonAddSheet$addPages$1 = new LessonSheetsKt$LessonAddSheet$addPages$1(this.$crop, this.$recognize, this.$state, this.$rememberImportSheet, this.$status$delegate, this.$context, this.$source, this.$requestWidth, this.$requestHeight, this.$requestRotation, this.$requestFirst, this.$requestLast, this.$scope, this.$append, this.$captureName$delegate, this.$scanCorners$delegate, this.$editingScan$delegate, this.$job$delegate, continuation);
        lessonSheetsKt$LessonAddSheet$addPages$1.L$0 = obj;
        return lessonSheetsKt$LessonAddSheet$addPages$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LessonSheetsKt$LessonAddSheet$addPages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Job> mutableState;
        Job job;
        String str;
        Object objWithContext;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableState<String> mutableState2 = this.$status$delegate;
                    if (this.$crop != null) {
                        str = "导入扫描…";
                    } else {
                        str = this.$recognize ? "识别表格并裁剪…" : "导入中…";
                    }
                    mutableState2.setValue(str);
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new LessonSheetsKt$LessonAddSheet$addPages$1$pages$1(this.$crop, this.$context, this.$source, this.$requestWidth, this.$requestHeight, this.$requestRotation, this.$recognize, this.$requestFirst, this.$requestLast, this.$scope, this.$status$delegate, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                }
                final List list = (List) objWithContext;
                CoroutineScopeKt.ensureActive(coroutineScope);
                WorkbenchState workbenchState = this.$state;
                CreationMode creationMode = CreationMode.LESSON;
                final boolean z = this.$append;
                workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$addPages$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt$LessonAddSheet$addPages$1.invokeSuspend$lambda$2(z, list, (EditorDraft) obj2);
                    }
                });
                LessonSheetsKt.LessonAddSheet$releaseCapture(this.$context, this.$captureName$delegate, this.$scanCorners$delegate, this.$editingScan$delegate);
                this.$rememberImportSheet.invoke(Boxing.boxBoolean(false));
                job = null;
                this.$state.setSheet(null);
                mutableState = this.$job$delegate;
            } catch (CancellationException e) {
                this.$status$delegate.setValue("已取消");
                throw e;
            } catch (Exception e2) {
                MutableState<String> mutableState3 = this.$status$delegate;
                String message = e2.getMessage();
                if (message == null) {
                    message = "导入失败，请重新选择";
                }
                mutableState3.setValue(message);
                mutableState = this.$job$delegate;
                job = null;
            }
            mutableState.setValue(job);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.$job$delegate.setValue(null);
            throw th;
        }
    }

    static final EditorDraft invokeSuspend$lambda$2(boolean z, List list, EditorDraft editorDraft) {
        List list2;
        LessonDocument lessonDocument;
        if (z) {
            lessonDocument = LessonDocument.copy$default(editorDraft.getLesson(), CollectionsKt.plus((Collection) editorDraft.getLesson().getPages(), (Iterable) list), null, null, null, null, 28, null);
            list2 = list;
        } else {
            list2 = list;
            lessonDocument = new LessonDocument(list2, null, null, null, null, 30, null);
        }
        if (lessonDocument.getPages().size() <= 100) {
            Iterator<T> it = lessonDocument.getPages().iterator();
            long length = 0;
            while (it.hasNext()) {
                length += (long) ((LessonPage) it.next()).getBackground().length();
            }
            if (length <= 20971520) {
                return LessonDocumentKt.lessonTarget(editorDraft, lessonDocument, lessonDocument.getPages().size() - list2.size(), null);
            }
        }
        throw new IllegalArgumentException("教案最多100页，背景总大小不能超过20MB".toString());
    }
}
