package com.example.xie.workbench;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: compiled from: NoteOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/NoteDemoStep;", "", MessageBundle.TITLE_ENTRY, "", "caption", "id", "scene", "Lcom/example/xie/workbench/NoteDemoScene;", "chineseVoice", "", "targets", "", "sheet", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/NoteDemoScene;ILjava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCaption", "getId", "getScene", "()Lcom/example/xie/workbench/NoteDemoScene;", "getChineseVoice", "()I", "getTargets", "()Ljava/util/List;", "getSheet", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class NoteDemoStep {
    public static final int $stable = 8;
    private final String caption;
    private final int chineseVoice;
    private final String id;
    private final NoteDemoScene scene;
    private final String sheet;
    private final List<String> targets;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoteDemoStep copy$default(NoteDemoStep noteDemoStep, String str, String str2, String str3, NoteDemoScene noteDemoScene, int i, List list, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = noteDemoStep.title;
        }
        if ((i2 & 2) != 0) {
            str2 = noteDemoStep.caption;
        }
        if ((i2 & 4) != 0) {
            str3 = noteDemoStep.id;
        }
        if ((i2 & 8) != 0) {
            noteDemoScene = noteDemoStep.scene;
        }
        if ((i2 & 16) != 0) {
            i = noteDemoStep.chineseVoice;
        }
        if ((i2 & 32) != 0) {
            list = noteDemoStep.targets;
        }
        if ((i2 & 64) != 0) {
            str4 = noteDemoStep.sheet;
        }
        List list2 = list;
        String str5 = str4;
        int i3 = i;
        String str6 = str3;
        return noteDemoStep.copy(str, str2, str6, noteDemoScene, i3, list2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NoteDemoScene getScene() {
        return this.scene;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getChineseVoice() {
        return this.chineseVoice;
    }

    public final List<String> component6() {
        return this.targets;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSheet() {
        return this.sheet;
    }

    public final NoteDemoStep copy(String title, String caption, String id, NoteDemoScene scene, int chineseVoice, List<String> targets, String sheet) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(targets, "targets");
        return new NoteDemoStep(title, caption, id, scene, chineseVoice, targets, sheet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteDemoStep)) {
            return false;
        }
        NoteDemoStep noteDemoStep = (NoteDemoStep) other;
        return Intrinsics.areEqual(this.title, noteDemoStep.title) && Intrinsics.areEqual(this.caption, noteDemoStep.caption) && Intrinsics.areEqual(this.id, noteDemoStep.id) && this.scene == noteDemoStep.scene && this.chineseVoice == noteDemoStep.chineseVoice && Intrinsics.areEqual(this.targets, noteDemoStep.targets) && Intrinsics.areEqual(this.sheet, noteDemoStep.sheet);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.title.hashCode() * 31) + this.caption.hashCode()) * 31) + this.id.hashCode()) * 31) + this.scene.hashCode()) * 31) + Integer.hashCode(this.chineseVoice)) * 31) + this.targets.hashCode()) * 31;
        String str = this.sheet;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NoteDemoStep(title=" + this.title + ", caption=" + this.caption + ", id=" + this.id + ", scene=" + this.scene + ", chineseVoice=" + this.chineseVoice + ", targets=" + this.targets + ", sheet=" + this.sheet + ")";
    }

    public NoteDemoStep(String title, String caption, String id, NoteDemoScene scene, int i, List<String> targets, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(targets, "targets");
        this.title = title;
        this.caption = caption;
        this.id = id;
        this.scene = scene;
        this.chineseVoice = i;
        this.targets = targets;
        this.sheet = str;
    }

    public /* synthetic */ NoteDemoStep(String str, String str2, String str3, NoteDemoScene noteDemoScene, int i, List list, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, noteDemoScene, i, list, (i2 & 64) != 0 ? null : str4);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final String getId() {
        return this.id;
    }

    public final NoteDemoScene getScene() {
        return this.scene;
    }

    public final int getChineseVoice() {
        return this.chineseVoice;
    }

    public final List<String> getTargets() {
        return this.targets;
    }

    public final String getSheet() {
        return this.sheet;
    }
}
