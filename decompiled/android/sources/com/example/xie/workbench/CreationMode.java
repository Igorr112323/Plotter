package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/CreationMode;", "", AnnotatedPrivateKey.LABEL, "", "route", "Lcom/example/xie/workbench/Route;", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/example/xie/workbench/Route;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getRoute", "()Lcom/example/xie/workbench/Route;", "getDescription", "NOTE", "GRID", "LESSON", "TABLE", "FONDANT", "isPageEditor", "", "()Z", "writingSource", "getWritingSource", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum CreationMode {
    NOTE("笔记", Route.NOTE, "输入文字，设置纸张、字体与排版"),
    GRID("格子", Route.GRID, "按行列填写内容，适合练字与作业"),
    LESSON("教案", Route.LESSON, "添加图片表格、文字框，按页编辑教案"),
    TABLE("表格", Route.TABLE, "打开PDF，编辑格子与文字框"),
    FONDANT("翻糖雕刻", Route.FONDANT, "生成文字轮廓，先预览边界再雕刻");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String description;
    private final String label;
    private final Route route;

    public static EnumEntries<CreationMode> getEntries() {
        return $ENTRIES;
    }

    CreationMode(String str, Route route, String str2) {
        this.label = str;
        this.route = route;
        this.description = str2;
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
