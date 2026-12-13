package com.example.xie.workbench.fonts;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\b\u0018\u0000 !2\u00020\u0001:\u0001!BE\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontEntryState;", "", "projectId", "", "name", "author", HintConstants.AUTOFILL_HINT_PASSWORD, "entryType", "character", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;C)V", "getProjectId", "()Ljava/lang/String;", "getName", "getAuthor", "getPassword", "getEntryType", "getCharacter", "()C", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
final /* data */ class FontEntryState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String author;
    private final char character;
    private final String entryType;
    private final String name;
    private final String password;
    private final String projectId;

    public FontEntryState() {
        this(null, null, null, null, null, (char) 0, 63, null);
    }

    public static /* synthetic */ FontEntryState copy$default(FontEntryState fontEntryState, String str, String str2, String str3, String str4, String str5, char c, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fontEntryState.projectId;
        }
        if ((i & 2) != 0) {
            str2 = fontEntryState.name;
        }
        if ((i & 4) != 0) {
            str3 = fontEntryState.author;
        }
        if ((i & 8) != 0) {
            str4 = fontEntryState.password;
        }
        if ((i & 16) != 0) {
            str5 = fontEntryState.entryType;
        }
        if ((i & 32) != 0) {
            c = fontEntryState.character;
        }
        String str6 = str5;
        char c2 = c;
        return fontEntryState.copy(str, str2, str3, str4, str6, c2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEntryType() {
        return this.entryType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final char getCharacter() {
        return this.character;
    }

    public final FontEntryState copy(String projectId, String name, String author, String password, String entryType, char character) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        return new FontEntryState(projectId, name, author, password, entryType, character);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontEntryState)) {
            return false;
        }
        FontEntryState fontEntryState = (FontEntryState) other;
        return Intrinsics.areEqual(this.projectId, fontEntryState.projectId) && Intrinsics.areEqual(this.name, fontEntryState.name) && Intrinsics.areEqual(this.author, fontEntryState.author) && Intrinsics.areEqual(this.password, fontEntryState.password) && Intrinsics.areEqual(this.entryType, fontEntryState.entryType) && this.character == fontEntryState.character;
    }

    public int hashCode() {
        String str = this.projectId;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31) + this.author.hashCode()) * 31) + this.password.hashCode()) * 31) + this.entryType.hashCode()) * 31) + Character.hashCode(this.character);
    }

    public String toString() {
        return "FontEntryState(projectId=" + this.projectId + ", name=" + this.name + ", author=" + this.author + ", password=" + this.password + ", entryType=" + this.entryType + ", character=" + this.character + ")";
    }

    public FontEntryState(String str, String name, String author, String password, String entryType, char c) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        this.projectId = str;
        this.name = name;
        this.author = author;
        this.password = password;
        this.entryType = entryType;
        this.character = c;
    }

    public /* synthetic */ FontEntryState(String str, String str2, String str3, String str4, String str5, char c, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "中文6900字库" : str5, (i & 32) != 0 ? (char) 27704 : c);
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    /* JADX INFO: compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontEntryState$Companion;", "", "<init>", "()V", "from", "Lcom/example/xie/workbench/fonts/FontEntryState;", "project", "Lcom/example/xie/workbench/fonts/GlyphProject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FontEntryState from(GlyphProject project) {
            if (project != null) {
                return new FontEntryState(project.getId(), project.getName(), project.getAuthor(), project.getDownloadPassword(), project.getEntryType(), (char) 0, 32, null);
            }
            return new FontEntryState(null, null, null, null, null, (char) 0, 63, null);
        }
    }

    public final char getCharacter() {
        return this.character;
    }

    public final String getEntryType() {
        return this.entryType;
    }
}
