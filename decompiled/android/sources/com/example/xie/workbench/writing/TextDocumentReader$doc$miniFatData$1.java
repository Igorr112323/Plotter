package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextDocumentReader.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class TextDocumentReader$doc$miniFatData$1 extends FunctionReferenceImpl implements Function1<Integer, byte[]> {
    final /* synthetic */ byte[] $bytes;
    final /* synthetic */ int $sector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextDocumentReader$doc$miniFatData$1(int i, byte[] bArr) {
        super(1, Intrinsics.Kotlin.class, "block", "doc$block(I[BI)[B", 0);
        this.$sector = i;
        this.$bytes = bArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ byte[] invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final byte[] invoke(int i) {
        byte[] doc$block;
        doc$block = TextDocumentReader.doc$block(this.$sector, this.$bytes, i);
        return doc$block;
    }
}
