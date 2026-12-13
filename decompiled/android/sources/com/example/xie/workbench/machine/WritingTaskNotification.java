package com.example.xie.workbench.machine;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.example.xie.C1825R;
import com.example.xie.MainActivity;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WritingTaskNotification.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J<\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u0011¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingTaskNotification;", "", "<init>", "()V", NotificationCompat.CATEGORY_PROGRESS, "", "motion", "Lcom/example/xie/workbench/machine/MotionController;", "build", "Landroid/app/Notification;", "context", "Landroid/content/Context;", "channel", "", "finished", "", "actionIntent", "Lkotlin/Function1;", "Landroid/content/Intent;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingTaskNotification {
    public static final int $stable = 0;
    public static final WritingTaskNotification INSTANCE = new WritingTaskNotification();

    private WritingTaskNotification() {
    }

    public final int progress(MotionController motion) {
        Intrinsics.checkNotNullParameter(motion, "motion");
        if (motion.getTotal() > 0) {
            return RangesKt.coerceIn((int) ((((long) motion.getAcknowledged()) * 100) / ((long) motion.getTotal())), 0, 100);
        }
        return 0;
    }

    public static /* synthetic */ Notification build$default(WritingTaskNotification writingTaskNotification, Context context, String str, MotionController motionController, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return writingTaskNotification.build(context, str, motionController, z, function1);
    }

    public final Notification build(Context context, String channel, MotionController motion, boolean finished, Function1<? super String, ? extends Intent> actionIntent) {
        String title;
        MotionController.ResultNotice resultNotice;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(motion, "motion");
        Intrinsics.checkNotNullParameter(actionIntent, "actionIntent");
        if (finished && motion.getPhase() == MotionController.Phase.COMPLETED) {
            title = "书写已完成";
        } else if (finished && (resultNotice = motion.getResultNotice()) != null && resultNotice.getTemporary()) {
            MotionController.ResultNotice resultNotice2 = motion.getResultNotice();
            Intrinsics.checkNotNull(resultNotice2);
            title = resultNotice2.getTitle();
        } else if (finished && motion.getResultNotice() == null) {
            title = "书写已停止";
        } else if (finished) {
            title = "书写已中断";
        } else if (motion.getPhase() == MotionController.Phase.STOPPING) {
            title = "正在停止";
        } else {
            title = CollectionsKt.listOf((Object[]) new MotionController.Phase[]{MotionController.Phase.PAUSED, MotionController.Phase.PAUSING}).contains(motion.getPhase()) ? "书写已暂停" : "书写进行中";
        }
        Notification.Builder autoCancel = new Notification.Builder(context, channel).setSmallIcon(C1825R.drawable.lucide_pen_line).setContentTitle(UiRuntime.INSTANCE.text(title)).setContentText(UiRuntime.INSTANCE.text(finished ? "点击返回软件" : "已发送 " + progress(motion) + "% · 点击返回软件")).setContentIntent(PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class).addFlags(603979776), 201326592)).setCategory(NotificationCompat.CATEGORY_SERVICE).setVisibility(0).setOnlyAlertOnce(true).setOngoing(!finished).setAutoCancel(finished);
        Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
        if (Build.VERSION.SDK_INT >= 31) {
            autoCancel.setForegroundServiceBehavior(1);
        }
        if (!finished) {
            autoCancel.setProgress(100, progress(motion), false);
            if (motion.getCanResume()) {
                build$add(context, actionIntent, autoCancel, WritingBackgroundService.ACTION_RESUME, "恢复");
            } else if (motion.getCanPause()) {
                build$add(context, actionIntent, autoCancel, WritingBackgroundService.ACTION_PAUSE, "暂停");
            }
            if (motion.getCanStop()) {
                build$add(context, actionIntent, autoCancel, WritingBackgroundService.ACTION_STOP, "停止");
            }
        }
        Notification notificationBuild = autoCancel.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private static final void build$add(Context context, Function1<? super String, ? extends Intent> function1, Notification.Builder builder, String str, String str2) {
        builder.addAction(new Notification.Action.Builder((Icon) null, UiRuntime.INSTANCE.text(str2), PendingIntent.getService(context, 0, function1.invoke(str), 201326592)).build());
    }
}
