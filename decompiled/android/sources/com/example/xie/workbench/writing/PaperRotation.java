package com.example.xie.workbench.writing;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.PageParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaperRotation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/writing/PaperRotation;", "", "<init>", "()V", "point", "Lcom/example/xie/workbench/writing/PenPoint;", "mode", "Lcom/example/xie/workbench/CreationMode;", "p", "Lcom/example/xie/workbench/PageParameters;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PaperRotation {
    public static final int $stable = 0;
    public static final PaperRotation INSTANCE = new PaperRotation();

    private PaperRotation() {
    }

    public final PenPoint point(PenPoint point, CreationMode mode, PageParameters p) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.getRotation() != 0) {
            if (mode == CreationMode.GRID) {
                int rotation = p.getRotation();
                if (rotation == 90) {
                    return new PenPoint(p.getHeight() - point.getY(), point.getX());
                }
                if (rotation == 180) {
                    return new PenPoint(p.getWidth() - point.getX(), p.getHeight() - point.getY());
                }
            } else {
                float width = p.getWidth() / 2.0f;
                float height = p.getHeight() / 2.0f;
                float x = point.getX() - width;
                float y = point.getY() - height;
                int rotation2 = p.getRotation();
                if (rotation2 == 90) {
                    return new PenPoint(width - y, height + x);
                }
                if (rotation2 == 180) {
                    return new PenPoint(width - x, height - y);
                }
            }
        }
        return point;
    }
}
