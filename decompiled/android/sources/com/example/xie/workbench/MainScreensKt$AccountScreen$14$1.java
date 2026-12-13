package com.example.xie.workbench;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.auth.AuthenticationState;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: MainScreens.kt */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, m444d2 = {"<anonymous>", "", "release", "Lcom/example/xie/workbench/auth/AppUpdate;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$14$1", m455f = "MainScreens.kt", m456i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, m457l = {199, 180}, m458m = "invokeSuspend", m459n = {"release", NotificationCompat.CATEGORY_PROGRESS, Scopes.PROFILE, "task", "$this$withLock_u24default$iv", "$i$f$withLock", "release", NotificationCompat.CATEGORY_PROGRESS, Scopes.PROFILE, "task", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-MainScreensKt$AccountScreen$14$1$file$1"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class MainScreensKt$AccountScreen$14$1 extends SuspendLambda implements Function3<AppUpdate, Function1<? super String, ? extends Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthenticationState $auth;
    final /* synthetic */ Context $context;
    final /* synthetic */ WorkbenchState $state;
    int I$0;
    int I$1;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainScreensKt$AccountScreen$14$1(WorkbenchState workbenchState, AuthenticationState authenticationState, Context context, Continuation<? super MainScreensKt$AccountScreen$14$1> continuation) {
        super(3, continuation);
        this.$state = workbenchState;
        this.$auth = authenticationState;
        this.$context = context;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(AppUpdate appUpdate, Function1<? super String, Unit> function1, Continuation<? super Unit> continuation) {
        MainScreensKt$AccountScreen$14$1 mainScreensKt$AccountScreen$14$1 = new MainScreensKt$AccountScreen$14$1(this.$state, this.$auth, this.$context, continuation);
        mainScreensKt$AccountScreen$14$1.L$0 = appUpdate;
        mainScreensKt$AccountScreen$14$1.L$1 = function1;
        return mainScreensKt$AccountScreen$14$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(AppUpdate appUpdate, Function1<? super String, ? extends Unit> function1, Continuation<? super Unit> continuation) {
        return invoke2(appUpdate, (Function1<? super String, Unit>) function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MainScreensKt$AccountScreen$14$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
