package com.example.xie.workbench.fondant;

import com.example.xie.workbench.writing.SfntFontInfo;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: FondantFontCoverage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantFontCoverage;", "", "file", "Ljava/io/File;", "index", "", "<init>", "(Ljava/io/File;I)V", OptionalModuleUtils.FACE, "Lcom/example/xie/workbench/writing/SfntFontInfo;", "missing", "", TextBundle.TEXT_ENTRY, "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantFontCoverage {
    public static final int $stable = 8;
    private final SfntFontInfo face;

    public FondantFontCoverage(File file, int i) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.face = new SfntFontInfo(file, i);
    }

    public /* synthetic */ FondantFontCoverage(File file, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 0 : i);
    }

    public final List<Integer> missing(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.face.missing(text);
    }
}
