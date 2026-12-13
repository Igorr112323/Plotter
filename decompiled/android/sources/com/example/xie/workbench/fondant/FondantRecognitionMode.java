package com.example.xie.workbench.fondant;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FondantWorkspace.kt */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantRecognitionMode;", "", AnnotatedPrivateKey.LABEL, "", "description", "smoothing", "", "minimum", "", "tolerance", "join", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IFFF)V", "getLabel", "()Ljava/lang/String;", "getDescription", "getSmoothing", "()I", "getMinimum", "()F", "getTolerance", "getJoin", "STANDARD", "DETAIL", "CLEAN", "applyTo", "Lcom/example/xie/workbench/fondant/FondantWorkspace;", "workspace", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FondantRecognitionMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FondantRecognitionMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String description;
    private final float join;
    private final String label;
    private final float minimum;
    private final int smoothing;
    private final float tolerance;
    public static final FondantRecognitionMode STANDARD = new FondantRecognitionMode("STANDARD", 0, "标准（推荐）", "适合大多数图片和文字", 1, 0.3f, 0.1f, 0.15f);
    public static final FondantRecognitionMode DETAIL = new FondantRecognitionMode("DETAIL", 1, "保留细节", "适合细线、小字和复杂图案", 0, 0.1f, 0.05f, 0.05f);
    public static final FondantRecognitionMode CLEAN = new FondantRecognitionMode("CLEAN", 2, "平滑去噪", "减少杂点，让轮廓更平滑", 2, 0.8f, 0.2f, 0.2f);

    private static final /* synthetic */ FondantRecognitionMode[] $values() {
        return new FondantRecognitionMode[]{STANDARD, DETAIL, CLEAN};
    }

    public static EnumEntries<FondantRecognitionMode> getEntries() {
        return $ENTRIES;
    }

    public static FondantRecognitionMode valueOf(String str) {
        return (FondantRecognitionMode) Enum.valueOf(FondantRecognitionMode.class, str);
    }

    public static FondantRecognitionMode[] values() {
        return (FondantRecognitionMode[]) $VALUES.clone();
    }

    private FondantRecognitionMode(String str, int i, String str2, String str3, int i2, float f, float f2, float f3) {
        this.label = str2;
        this.description = str3;
        this.smoothing = i2;
        this.minimum = f;
        this.tolerance = f2;
        this.join = f3;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getJoin() {
        return this.join;
    }

    public final float getMinimum() {
        return this.minimum;
    }

    public final int getSmoothing() {
        return this.smoothing;
    }

    public final float getTolerance() {
        return this.tolerance;
    }

    static {
        FondantRecognitionMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    public final FondantWorkspace applyTo(FondantWorkspace workspace) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        return FondantWorkspace.copy$default(workspace, null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, null, 0, this.smoothing, this.minimum, this.tolerance, this.join, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33431551, null);
    }

    /* compiled from: FondantWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantRecognitionMode$Companion;", "", "<init>", "()V", "from", "Lcom/example/xie/workbench/fondant/FondantRecognitionMode;", "workspace", "Lcom/example/xie/workbench/fondant/FondantWorkspace;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FondantRecognitionMode from(FondantWorkspace workspace) {
            Object obj;
            Intrinsics.checkNotNullParameter(workspace, "workspace");
            Iterator<E> it = FondantRecognitionMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                FondantRecognitionMode fondantRecognitionMode = (FondantRecognitionMode) obj;
                if (fondantRecognitionMode.getSmoothing() == workspace.getSmoothing() && fondantRecognitionMode.getMinimum() == workspace.getMinimum() && fondantRecognitionMode.getTolerance() == workspace.getTolerance() && fondantRecognitionMode.getJoin() == workspace.getJoin()) {
                    break;
                }
            }
            return (FondantRecognitionMode) obj;
        }
    }
}
