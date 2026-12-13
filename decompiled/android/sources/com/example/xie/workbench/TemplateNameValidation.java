package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateSaveDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m444d2 = {"Lcom/example/xie/workbench/TemplateNameValidation;", "", "<init>", "()V", "error", "", "name", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class TemplateNameValidation {
    public static final int $stable = 0;
    public static final TemplateNameValidation INSTANCE = new TemplateNameValidation();

    private TemplateNameValidation() {
    }

    public final String error(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = name;
        if (StringsKt.isBlank(str)) {
            return "请输入模版名称";
        }
        if (StringsKt.trim((CharSequence) str).toString().length() > 40) {
            return "模版名称不能超过 40 个字符";
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n' || cCharAt == '\r') {
                return "模版名称不能包含换行";
            }
        }
        return null;
    }
}
