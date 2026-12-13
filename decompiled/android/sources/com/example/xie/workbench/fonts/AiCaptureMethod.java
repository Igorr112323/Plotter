package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: AiCaptureDialogs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "", AnnotatedPrivateKey.LABEL, "", "tag", "namePrefix", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getTag", "Scan", "Template", "Photo", "Components", "resultName", "base", "index", "", "serial", "resultName$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum AiCaptureMethod {
    Scan("扫码生成", "scan", "扫码"),
    Template("模版生成", "template", "模板"),
    Photo("照片生成", "photo", "照片"),
    Components("笔划生成", "components", "笔划");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;
    private final String namePrefix;
    private final String tag;

    public static EnumEntries<AiCaptureMethod> getEntries() {
        return $ENTRIES;
    }

    AiCaptureMethod(String str, String str2, String str3) {
        this.label = str;
        this.tag = str2;
        this.namePrefix = str3;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTag() {
        return this.tag;
    }

    public static /* synthetic */ String resultName$app$default(AiCaptureMethod aiCaptureMethod, String str, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resultName");
        }
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return aiCaptureMethod.resultName$app(str, i, i2);
    }

    public final String resultName$app(String base, int index, int serial) {
        Intrinsics.checkNotNullParameter(base, "base");
        String str = " " + this.namePrefix + ((char) (index + 65)) + (serial > 1 ? " (" + serial + ")" : "");
        return StringsKt.take(base, 32 - str.length()) + str;
    }
}
