package com.example.xie.workbench.lesson;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LessonImageImport.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonImageImport", m455f = "LessonImageImport.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m457l = {87, 96}, m458m = "read", m459n = {"context", "uri", NotificationCompat.CATEGORY_PROGRESS, "temporary", "result", "pdf", "p", "bitmap", "width", "height", "rotate", "recognize", "first", "last", "$i$a$-use-LessonImageImport$read$3", "index", "$i$a$-use-LessonImageImport$read$3$2", "scale", "context", "uri", NotificationCompat.CATEGORY_PROGRESS, "temporary", "result", "bitmap", "width", "height", "rotate", "recognize", "first", "last"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$8", "L$9", "F$0", "F$1", "I$0", "Z$0", "I$1", "I$2", "I$3", "I$4", "I$5", "F$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "F$0", "F$1", "I$0", "Z$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
final class LessonImageImport$read$1 extends ContinuationImpl {
    float F$0;
    float F$1;
    float F$2;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LessonImageImport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LessonImageImport$read$1(LessonImageImport lessonImageImport, Continuation<? super LessonImageImport$read$1> continuation) {
        super(continuation);
        this.this$0 = lessonImageImport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.read(null, null, 0.0f, 0.0f, 0, false, 0, 0, null, this);
    }
}
