package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: SessionLogBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/SessionLogChannel;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "OPERATIONS", "WRITING", "EXCEPTIONS", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum SessionLogChannel {
    OPERATIONS("操作日志"),
    WRITING("书写日志"),
    EXCEPTIONS("异常日志");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    public static EnumEntries<SessionLogChannel> getEntries() {
        return $ENTRIES;
    }

    SessionLogChannel(String str) {
        this.label = str;
    }

    public final String getLabel() {
        return this.label;
    }
}
