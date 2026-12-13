package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/CreationMode;", "", AnnotatedPrivateKey.LABEL, "", "route", "Lcom/example/xie/workbench/Route;", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/example/xie/workbench/Route;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getRoute", "()Lcom/example/xie/workbench/Route;", "getDescription", "NOTE", "GRID", "LESSON", "TABLE", "FONDANT", "isPageEditor", "", "()Z", "writingSource", "getWritingSource", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CreationMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CreationMode[] $VALUES;
    private final String description;
    private final String label;
    private final Route route;
    public static final CreationMode NOTE = new CreationMode("NOTE", 0, "笔记", Route.NOTE, "输入文字，设置纸张、字体与排版");
    public static final CreationMode GRID = new CreationMode("GRID", 1, "格子", Route.GRID, "按行列填写内容，适合练字与作业");
    public static final CreationMode LESSON = new CreationMode("LESSON", 2, "教案", Route.LESSON, "添加图片表格、文字框，按页编辑教案");
    public static final CreationMode TABLE = new CreationMode("TABLE", 3, "表格", Route.TABLE, "打开PDF，编辑格子与文字框");
    public static final CreationMode FONDANT = new CreationMode("FONDANT", 4, "翻糖雕刻", Route.FONDANT, "生成文字轮廓，先预览边界再雕刻");

    private static final /* synthetic */ CreationMode[] $values() {
        return new CreationMode[]{NOTE, GRID, LESSON, TABLE, FONDANT};
    }

    public static EnumEntries<CreationMode> getEntries() {
        return $ENTRIES;
    }

    public static CreationMode valueOf(String str) {
        return (CreationMode) Enum.valueOf(CreationMode.class, str);
    }

    public static CreationMode[] values() {
        return (CreationMode[]) $VALUES.clone();
    }

    private CreationMode(String str, int i, String str2, Route route, String str3) {
        this.label = str2;
        this.route = route;
        this.description = str3;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Route getRoute() {
        return this.route;
    }

    static {
        CreationMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final boolean isPageEditor() {
        return this == LESSON || this == TABLE;
    }

    public final String getWritingSource() {
        if (isPageEditor()) {
            return "MobileNOTE";
        }
        return "Mobile" + name();
    }
}
