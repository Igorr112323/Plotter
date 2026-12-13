package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextDocumentReader.kt */
@Metadata(m443d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m444d2 = {"com/example/xie/workbench/writing/TextDocumentReader$doc$Entry", "", "name", "", "start", "", "size", "<init>", "(Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getStart", "()I", "getSize", "component1", "component2", "component3", "copy", "(Ljava/lang/String;II)Lcom/example/xie/workbench/writing/TextDocumentReader$doc$Entry;", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TextDocumentReader$doc$Entry {
    private final String name;
    private final int size;
    private final int start;

    public static /* synthetic */ TextDocumentReader$doc$Entry copy$default(TextDocumentReader$doc$Entry textDocumentReader$doc$Entry, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = textDocumentReader$doc$Entry.name;
        }
        if ((i3 & 2) != 0) {
            i = textDocumentReader$doc$Entry.start;
        }
        if ((i3 & 4) != 0) {
            i2 = textDocumentReader$doc$Entry.size;
        }
        return textDocumentReader$doc$Entry.copy(str, i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final TextDocumentReader$doc$Entry copy(String name, int start, int size) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new TextDocumentReader$doc$Entry(name, start, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextDocumentReader$doc$Entry)) {
            return false;
        }
        TextDocumentReader$doc$Entry textDocumentReader$doc$Entry = (TextDocumentReader$doc$Entry) other;
        return Intrinsics.areEqual(this.name, textDocumentReader$doc$Entry.name) && this.start == textDocumentReader$doc$Entry.start && this.size == textDocumentReader$doc$Entry.size;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.size);
    }

    public String toString() {
        return "Entry(name=" + this.name + ", start=" + this.start + ", size=" + this.size + ")";
    }

    public TextDocumentReader$doc$Entry(String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.start = i;
        this.size = i2;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getStart() {
        return this.start;
    }
}
