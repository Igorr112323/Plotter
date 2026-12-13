package com.example.xie.workbench.localization;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalizedUi.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nH\u0016J\u0018\u0010\f\u001a\u0012 \u000b*\b\u0018\u00010\rR\u00020\b0\rR\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/localization/DisplayContext;", "Landroid/content/ContextWrapper;", "base", "Landroid/content/Context;", "localized", "<init>", "(Landroid/content/Context;Landroid/content/Context;)V", "getResources", "Landroid/content/res/Resources;", "getAssets", "Landroid/content/res/AssetManager;", "kotlin.jvm.PlatformType", "getTheme", "Landroid/content/res/Resources$Theme;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
final class DisplayContext extends ContextWrapper {
    private final Context localized;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayContext(Context base, Context localized) {
        super(base);
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(localized, "localized");
        this.localized = localized;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.localized.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.localized.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return this.localized.getTheme();
    }
}
