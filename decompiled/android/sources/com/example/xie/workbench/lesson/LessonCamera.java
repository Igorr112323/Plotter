package com.example.xie.workbench.lesson;

import android.content.Context;
import android.net.Uri;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: LessonCamera.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonCamera;", "", "<init>", "()V", "DIRECTORY", "", "namePattern", "Lkotlin/text/Regex;", "create", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", "name", "uri", "Landroid/net/Uri;", "hasPhoto", "", "discard", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonCamera {
    private static final String DIRECTORY = "lesson-camera";
    public static final LessonCamera INSTANCE = new LessonCamera();
    private static final Regex namePattern = new Regex("capture-[A-Za-z0-9_-]+\\.jpg");
    public static final int $stable = 8;

    private LessonCamera() {
    }

    public final String create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getCacheDir(), DIRECTORY);
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IllegalStateException("无法准备拍照，请重试".toString());
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - CalendarModelKt.MillisecondsIn24Hours;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            Regex regex = namePattern;
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (regex.matches(name) && file2.lastModified() < jCurrentTimeMillis) {
                arrayList.add(file2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        String name2 = File.createTempFile("capture-", ".jpg", file).getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return name2;
    }

    private final File file(Context context, String name) throws IOException {
        if (!namePattern.matches(name)) {
            throw new IllegalArgumentException("拍照文件无效，请重拍".toString());
        }
        File canonicalFile = new File(context.getCacheDir(), DIRECTORY).getCanonicalFile();
        File canonicalFile2 = new File(canonicalFile, name).getCanonicalFile();
        if (!Intrinsics.areEqual(canonicalFile2.getParentFile(), canonicalFile)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Intrinsics.checkNotNullExpressionValue(canonicalFile2, "also(...)");
        return canonicalFile2;
    }

    public final Uri uri(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".lesson.camera", file(context, name));
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    public final boolean hasPhoto(Context context, String name) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        File file = file(context, name);
        return file.isFile() && file.length() > 0;
    }

    public final void discard(Context context, String name) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (name == null) {
            return;
        }
        File file = file(context, name);
        try {
            Result.Companion companion = Result.INSTANCE;
            LessonCamera lessonCamera = this;
            context.revokeUriPermission(uri(context, name), 3);
            Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        file.delete();
    }
}
