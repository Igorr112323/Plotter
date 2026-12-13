package com.example.xie.workbench.lesson;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: LessonCamera.kt */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\"&\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m444d2 = {"LocalLessonImportRecovery", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function1;", "", "", "getLocalLessonImportRecovery", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonCameraKt {
    private static final ProvidableCompositionLocal<Function1<Boolean, Unit>> LocalLessonImportRecovery = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.xie.workbench.lesson.LessonCameraKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LessonCameraKt.LocalLessonImportRecovery$lambda$1();
        }
    });

    static final Function1 LocalLessonImportRecovery$lambda$1() {
        return new Function1() { // from class: com.example.xie.workbench.lesson.LessonCameraKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                ((Boolean) obj).booleanValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        };
    }

    public static final ProvidableCompositionLocal<Function1<Boolean, Unit>> getLocalLessonImportRecovery() {
        return LocalLessonImportRecovery;
    }
}
