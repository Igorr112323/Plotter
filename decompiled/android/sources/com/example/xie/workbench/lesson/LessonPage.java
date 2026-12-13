package com.example.xie.workbench.lesson;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LessonDocument.kt */
@Metadata(m443d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003Ju\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0012HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00064"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonPage;", "", "id", "", "name", "width", "", "height", "background", "backgroundOpacity", "elements", "", "Lcom/example/xie/workbench/lesson/LessonElement;", "outputBorders", "", "originAdjustment", "Lcom/example/xie/workbench/lesson/LessonOriginAdjustment;", "rotation", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFLjava/lang/String;FLjava/util/List;ZLcom/example/xie/workbench/lesson/LessonOriginAdjustment;I)V", "getId", "()Ljava/lang/String;", "getName", "getWidth", "()F", "getHeight", "getBackground", "getBackgroundOpacity", "getElements", "()Ljava/util/List;", "getOutputBorders", "()Z", "getOriginAdjustment", "()Lcom/example/xie/workbench/lesson/LessonOriginAdjustment;", "getRotation", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LessonPage {
    public static final int $stable = 8;
    private final String background;
    private final float backgroundOpacity;
    private final List<LessonElement> elements;
    private final float height;
    private final String id;
    private final String name;
    private final LessonOriginAdjustment originAdjustment;
    private final boolean outputBorders;
    private final int rotation;
    private final float width;

    public LessonPage() {
        this(null, null, 0.0f, 0.0f, null, 0.0f, null, false, null, 0, 1023, null);
    }

    public static /* synthetic */ LessonPage copy$default(LessonPage lessonPage, String str, String str2, float f, float f2, String str3, float f3, List list, boolean z, LessonOriginAdjustment lessonOriginAdjustment, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lessonPage.id;
        }
        if ((i2 & 2) != 0) {
            str2 = lessonPage.name;
        }
        if ((i2 & 4) != 0) {
            f = lessonPage.width;
        }
        if ((i2 & 8) != 0) {
            f2 = lessonPage.height;
        }
        if ((i2 & 16) != 0) {
            str3 = lessonPage.background;
        }
        if ((i2 & 32) != 0) {
            f3 = lessonPage.backgroundOpacity;
        }
        if ((i2 & 64) != 0) {
            list = lessonPage.elements;
        }
        if ((i2 & 128) != 0) {
            z = lessonPage.outputBorders;
        }
        if ((i2 & 256) != 0) {
            lessonOriginAdjustment = lessonPage.originAdjustment;
        }
        if ((i2 & 512) != 0) {
            i = lessonPage.rotation;
        }
        LessonOriginAdjustment lessonOriginAdjustment2 = lessonOriginAdjustment;
        int i3 = i;
        List list2 = list;
        boolean z2 = z;
        String str4 = str3;
        float f4 = f3;
        return lessonPage.copy(str, str2, f, f2, str4, f4, list2, z2, lessonOriginAdjustment2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* renamed from: component4, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* renamed from: component6, reason: from getter */
    public final float getBackgroundOpacity() {
        return this.backgroundOpacity;
    }

    public final List<LessonElement> component7() {
        return this.elements;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getOutputBorders() {
        return this.outputBorders;
    }

    /* renamed from: component9, reason: from getter */
    public final LessonOriginAdjustment getOriginAdjustment() {
        return this.originAdjustment;
    }

    public final LessonPage copy(String id, String name, float width, float height, String background, float backgroundOpacity, List<LessonElement> elements, boolean outputBorders, LessonOriginAdjustment originAdjustment, int rotation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new LessonPage(id, name, width, height, background, backgroundOpacity, elements, outputBorders, originAdjustment, rotation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonPage)) {
            return false;
        }
        LessonPage lessonPage = (LessonPage) other;
        return Intrinsics.areEqual(this.id, lessonPage.id) && Intrinsics.areEqual(this.name, lessonPage.name) && Float.compare(this.width, lessonPage.width) == 0 && Float.compare(this.height, lessonPage.height) == 0 && Intrinsics.areEqual(this.background, lessonPage.background) && Float.compare(this.backgroundOpacity, lessonPage.backgroundOpacity) == 0 && Intrinsics.areEqual(this.elements, lessonPage.elements) && this.outputBorders == lessonPage.outputBorders && Intrinsics.areEqual(this.originAdjustment, lessonPage.originAdjustment) && this.rotation == lessonPage.rotation;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + this.background.hashCode()) * 31) + Float.hashCode(this.backgroundOpacity)) * 31) + this.elements.hashCode()) * 31) + Boolean.hashCode(this.outputBorders)) * 31;
        LessonOriginAdjustment lessonOriginAdjustment = this.originAdjustment;
        return ((hashCode + (lessonOriginAdjustment == null ? 0 : lessonOriginAdjustment.hashCode())) * 31) + Integer.hashCode(this.rotation);
    }

    public String toString() {
        return "LessonPage(id=" + this.id + ", name=" + this.name + ", width=" + this.width + ", height=" + this.height + ", background=" + this.background + ", backgroundOpacity=" + this.backgroundOpacity + ", elements=" + this.elements + ", outputBorders=" + this.outputBorders + ", originAdjustment=" + this.originAdjustment + ", rotation=" + this.rotation + ")";
    }

    public LessonPage(String id, String name, float f, float f2, String background, float f3, List<LessonElement> elements, boolean z, LessonOriginAdjustment lessonOriginAdjustment, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.id = id;
        this.name = name;
        this.width = f;
        this.height = f2;
        this.background = background;
        this.backgroundOpacity = f3;
        this.elements = elements;
        this.outputBorders = z;
        this.originAdjustment = lessonOriginAdjustment;
        this.rotation = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LessonPage(java.lang.String r2, java.lang.String r3, float r4, float r5, java.lang.String r6, float r7, java.util.List r8, boolean r9, com.example.xie.workbench.lesson.LessonOriginAdjustment r10, int r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r1 = this;
            r13 = r12 & 1
            if (r13 == 0) goto L8
            java.lang.String r2 = com.example.xie.workbench.lesson.LessonDocumentKt.access$lessonId()
        L8:
            r13 = r12 & 2
            if (r13 == 0) goto Lf
            java.lang.String r3 = "教案页"
        Lf:
            r13 = r12 & 4
            if (r13 == 0) goto L15
            r4 = 1125384192(0x43140000, float:148.0)
        L15:
            r13 = r12 & 8
            if (r13 == 0) goto L1b
            r5 = 1129447424(0x43520000, float:210.0)
        L1b:
            r13 = r12 & 16
            if (r13 == 0) goto L21
            java.lang.String r6 = ""
        L21:
            r13 = r12 & 32
            if (r13 == 0) goto L27
            r7 = 1065353216(0x3f800000, float:1.0)
        L27:
            r13 = r12 & 64
            if (r13 == 0) goto L2f
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
        L2f:
            r13 = r12 & 128(0x80, float:1.8E-43)
            r0 = 0
            if (r13 == 0) goto L35
            r9 = r0
        L35:
            r13 = r12 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L3a
            r10 = 0
        L3a:
            r12 = r12 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L4a
            r13 = r0
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L55
        L4a:
            r13 = r11
            r12 = r10
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L55:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonPage.<init>(java.lang.String, java.lang.String, float, float, java.lang.String, float, java.util.List, boolean, com.example.xie.workbench.lesson.LessonOriginAdjustment, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final float getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final float getWidth() {
        return this.width;
    }

    public final String getBackground() {
        return this.background;
    }

    public final float getBackgroundOpacity() {
        return this.backgroundOpacity;
    }

    public final List<LessonElement> getElements() {
        return this.elements;
    }

    public final boolean getOutputBorders() {
        return this.outputBorders;
    }

    public final LessonOriginAdjustment getOriginAdjustment() {
        return this.originAdjustment;
    }

    public final int getRotation() {
        return this.rotation;
    }
}
