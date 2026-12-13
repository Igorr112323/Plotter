package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SessionLogBuffer.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/SessionLogChannel;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "OPERATIONS", "WRITING", "EXCEPTIONS", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class SessionLogChannel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SessionLogChannel[] $VALUES;
    private final String label;
    public static final SessionLogChannel OPERATIONS = new SessionLogChannel("OPERATIONS", 0, "操作日志");
    public static final SessionLogChannel WRITING = new SessionLogChannel("WRITING", 1, "书写日志");
    public static final SessionLogChannel EXCEPTIONS = new SessionLogChannel("EXCEPTIONS", 2, "异常日志");

    private static final /* synthetic */ SessionLogChannel[] $values() {
        return new SessionLogChannel[]{OPERATIONS, WRITING, EXCEPTIONS};
    }

    public static EnumEntries<SessionLogChannel> getEntries() {
        return $ENTRIES;
    }

    public static SessionLogChannel valueOf(String str) {
        return (SessionLogChannel) Enum.valueOf(SessionLogChannel.class, str);
    }

    public static SessionLogChannel[] values() {
        return (SessionLogChannel[]) $VALUES.clone();
    }

    private SessionLogChannel(String str, int i, String str2) {
        this.label = str2;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
        SessionLogChannel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
