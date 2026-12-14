package com.example.xie.workbench;

import kotlin.Metadata;

/* JADX INFO: compiled from: PreviewLineStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/PreviewLineStyle;", "", "<init>", "()V", "inkWidthPx", "", "paperScale", "gridWidthPx", "density", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PreviewLineStyle {
    public static final int $stable = 0;
    public static final PreviewLineStyle INSTANCE = new PreviewLineStyle();

    private PreviewLineStyle() {
    }

    public final float inkWidthPx(float paperScale) {
        return Math.max(paperScale * 0.24f, 0.85f);
    }

    public final float gridWidthPx(float density, float paperScale) {
        return Math.min(density * 0.25f, inkWidthPx(paperScale) * 0.5f);
    }
}
