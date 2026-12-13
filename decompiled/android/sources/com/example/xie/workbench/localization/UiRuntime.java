package com.example.xie.workbench.localization;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: UiCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/localization/UiRuntime;", "", "<init>", "()V", "<set-?>", "Lcom/example/xie/workbench/localization/UiLanguage;", "language", "getLanguage", "()Lcom/example/xie/workbench/localization/UiLanguage;", "setLanguage", "(Lcom/example/xie/workbench/localization/UiLanguage;)V", "language$delegate", "Landroidx/compose/runtime/MutableState;", "catalog", "Lcom/example/xie/workbench/localization/UiCatalog;", "initialize", "", "context", "Landroid/content/Context;", "use", TextBundle.TEXT_ENTRY, "", "source", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class UiRuntime {
    private static UiCatalog catalog;
    public static final UiRuntime INSTANCE = new UiRuntime();

    /* JADX INFO: renamed from: language$delegate, reason: from kotlin metadata */
    private static final MutableState language = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UiLanguage.SimplifiedChinese, null, 2, null);
    public static final int $stable = 8;

    private UiRuntime() {
    }

    private final void setLanguage(UiLanguage uiLanguage) {
        language.setValue(uiLanguage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UiLanguage getLanguage() {
        return (UiLanguage) language.getValue();
    }

    public final synchronized void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (catalog == null) {
            AssetManager assets = context.getApplicationContext().getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            catalog = new UiCatalog(assets);
        }
    }

    public final void use(UiLanguage language2) {
        Intrinsics.checkNotNullParameter(language2, "language");
        setLanguage(language2);
    }

    public final String text(String source) {
        String strTranslate;
        Intrinsics.checkNotNullParameter(source, "source");
        UiCatalog uiCatalog = catalog;
        return (uiCatalog == null || (strTranslate = uiCatalog.translate(source, getLanguage())) == null) ? source : strTranslate;
    }

    public final UiCatalog catalog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initialize(context);
        UiCatalog uiCatalog = catalog;
        Intrinsics.checkNotNull(uiCatalog);
        return uiCatalog;
    }
}
