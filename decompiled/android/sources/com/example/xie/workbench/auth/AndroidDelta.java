package com.example.xie.workbench.auth;

import androidx.core.app.NotificationCompat;
import com.google.mlkit.common.sdkinternal.Constants;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AndroidDelta.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002Jd\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidDelta;", "", "<init>", "()V", "FORMAT", "", "MAX_BYTES", "", "MAX_MANIFEST", "", "readBounded", "", "input", "Ljava/io/InputStream;", "limit", "hash", "file", "Ljava/io/File;", "check", "Lkotlin/Function0;", "", CMSAttributeTableGenerator.DIGEST, "restore", "bundle", "base", "output", "expectedHash", "expectedBytes", "packageName", "version", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidDelta {
    public static final int $stable = 0;
    public static final String FORMAT = "JGSX-ANDROID-DELTA-1";
    public static final AndroidDelta INSTANCE = new AndroidDelta();
    public static final long MAX_BYTES = 536870912;
    private static final int MAX_MANIFEST = 8388608;

    private AndroidDelta() {
    }

    private final byte[] readBounded(InputStream input, int limit) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[65536];
        while (true) {
            int i = input.read(bArr);
            if (i < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
            if (i > limit - byteArrayOutputStream.size()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String hash$default(AndroidDelta androidDelta, File file, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.auth.AndroidDelta$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return androidDelta.hash(file, function0);
    }

    public final String hash(File file, Function0<Unit> check) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(check, "check");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String strDigest = INSTANCE.digest(fileInputStream, check);
            CloseableKt.closeFinally(fileInputStream, null);
            return strDigest;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    private final String digest(InputStream input, Function0<Unit> check) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bArr = new byte[131072];
        while (true) {
            check.invoke();
            int i = input.read(bArr);
            if (i < 0) {
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.auth.AndroidDelta$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AndroidDelta.digest$lambda$2(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
            }
            messageDigest.update(bArr, 0, i);
        }
    }

    static final CharSequence digest$lambda$2(byte b) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:246:0x0521  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final void restore(File bundle, File base, File output, String expectedHash, long expectedBytes, String packageName, String version, Function0<Unit> check, Function1<? super Integer, Unit> progress) throws Throwable {
        boolean z;
        Throwable th;
        ?? r2;
        ?? r3;
        Throwable th2;
        BufferedOutputStream bufferedOutputStream;
        Throwable th3;
        String str;
        ?? output2 = output;
        Function0<Unit> check2 = check;
        String str2 = "bytes";
        String str3 = "copy";
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(output2, "output");
        Intrinsics.checkNotNullParameter(expectedHash, "expectedHash");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(check2, "check");
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (1 <= expectedBytes && expectedBytes < 536870913 && base.isFile()) {
            long length = bundle.length();
            if (1 <= length && length < 536870913) {
                if (Intrinsics.areEqual(base.getCanonicalPath(), output2.getCanonicalPath()) || Intrinsics.areEqual(bundle.getCanonicalPath(), output2.getCanonicalPath())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                try {
                    ZipFile zipFile = new ZipFile(bundle);
                    try {
                        ZipFile zipFile2 = zipFile;
                        int size = zipFile2.size();
                        try {
                            if (2 > size || size >= 100001) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                            Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                            List list = SequencesKt.toList(SequencesKt.asSequence(CollectionsKt.iterator(enumerationEntries)));
                            List list2 = list;
                            ZipFile zipFile3 = zipFile;
                            try {
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    try {
                                        arrayList.add(((ZipEntry) it.next()).getName());
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r3 = zipFile3;
                                    }
                                }
                                if (CollectionsKt.distinct(arrayList).size() != list.size()) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                List list3 = list;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    for (Iterator it2 = list3.iterator(); it2.hasNext(); it2 = it2) {
                                        ZipEntry zipEntry = (ZipEntry) it2.next();
                                        if (!Intrinsics.areEqual(zipEntry.getName(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME)) {
                                            Regex regex = new Regex("chunks/[0-9A-F]{64}");
                                            String name = zipEntry.getName();
                                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                            if (!regex.matches(name)) {
                                                throw new IllegalArgumentException("Failed requirement.".toString());
                                            }
                                        }
                                    }
                                }
                                ZipEntry entry = zipFile2.getEntry(Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME);
                                if (entry == null) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                long size2 = entry.getSize();
                                if (1 > size2 || size2 >= 8388609) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                InputStream inputStream = zipFile2.getInputStream(entry);
                                try {
                                    InputStream inputStream2 = inputStream;
                                    AndroidDelta androidDelta = INSTANCE;
                                    Intrinsics.checkNotNull(inputStream2);
                                    byte[] bounded = androidDelta.readBounded(inputStream2, 8388608);
                                    CloseableKt.closeFinally(inputStream, null);
                                    JSONObject jSONObject = new JSONObject(new String(bounded, Charsets.UTF_8));
                                    if (!Intrinsics.areEqual(jSONObject.getString("format"), FORMAT) || !Intrinsics.areEqual(jSONObject.getString("packageName"), packageName)) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    if (!Intrinsics.areEqual(jSONObject.getString("targetVersion"), version) || !StringsKt.equals(jSONObject.getString("targetSha256"), expectedHash, true) || jSONObject.getLong("targetBytes") != expectedBytes) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    JSONArray jSONArray = jSONObject.getJSONArray("baselines");
                                    int length2 = jSONArray.length();
                                    if (1 > length2 || length2 >= 17) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    String strHash = androidDelta.hash(base, check2);
                                    IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                    Iterator<Integer> it3 = intRangeUntil.iterator();
                                    while (it3.hasNext()) {
                                        arrayList2.add(jSONArray.getJSONObject(((IntIterator) it3).nextInt()));
                                    }
                                    Iterator it4 = arrayList2.iterator();
                                    Object obj = null;
                                    boolean z2 = false;
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            if (z2) {
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            Object next = it4.next();
                                            if (StringsKt.equals(((JSONObject) next).getString("sha256"), strHash, true)) {
                                                if (!z2) {
                                                    z2 = true;
                                                    obj = next;
                                                }
                                            }
                                        }
                                        obj = null;
                                        break;
                                    }
                                    JSONObject jSONObject2 = (JSONObject) obj;
                                    if (jSONObject2 == null) {
                                        throw new IllegalStateException("当前版本不匹配，请使用完整安装包".toString());
                                    }
                                    if (jSONObject2.getLong("bytes") != base.length()) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    JSONArray jSONArray2 = jSONObject2.getJSONArray("operations");
                                    int length3 = jSONArray2.length();
                                    if (1 > length3 || length3 >= 100001) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                    byte[] bArr = new byte[131072];
                                    RandomAccessFile randomAccessFile = new RandomAccessFile(base, PDPageLabelRange.STYLE_ROMAN_LOWER);
                                    try {
                                        RandomAccessFile randomAccessFile2 = randomAccessFile;
                                        OutputStream fileOutputStream = new FileOutputStream((File) output2);
                                        if (fileOutputStream instanceof BufferedOutputStream) {
                                            try {
                                                bufferedOutputStream = (BufferedOutputStream) fileOutputStream;
                                            } catch (Throwable th5) {
                                                th2 = th5;
                                                output2 = zipFile3;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th6) {
                                                    CloseableKt.closeFinally(randomAccessFile, th2);
                                                    throw th6;
                                                }
                                            }
                                        } else {
                                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                                        }
                                        BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
                                        try {
                                            BufferedOutputStream bufferedOutputStream3 = bufferedOutputStream2;
                                            int length4 = jSONArray2.length();
                                            long j = 0;
                                            int i = 0;
                                            while (i < length4) {
                                                try {
                                                    check2.invoke();
                                                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                                                    JSONArray jSONArray3 = jSONArray2;
                                                    long j2 = jSONObject3.getLong(str2);
                                                    if (j2 > 0 && j2 <= expectedBytes - j) {
                                                        int i2 = i;
                                                        String str4 = str2;
                                                        if (jSONObject3.has(str3) != jSONObject3.has("chunk")) {
                                                            if (!jSONObject3.has(str3)) {
                                                                str = str3;
                                                                String string = jSONObject3.getString("chunk");
                                                                Regex regex2 = new Regex("[0-9A-F]{64}");
                                                                Intrinsics.checkNotNull(string);
                                                                if (!regex2.matches(string) || j2 > 262144) {
                                                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                                                }
                                                                ZipEntry entry2 = zipFile2.getEntry("chunks/" + string);
                                                                if (entry2 == null) {
                                                                    throw new IllegalArgumentException("Required value was null.".toString());
                                                                }
                                                                if (entry2.getSize() != j2) {
                                                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                                                }
                                                                InputStream inputStream3 = zipFile2.getInputStream(entry2);
                                                                try {
                                                                    InputStream inputStream4 = inputStream3;
                                                                    AndroidDelta androidDelta2 = INSTANCE;
                                                                    Intrinsics.checkNotNull(inputStream4);
                                                                    byte[] bounded2 = androidDelta2.readBounded(inputStream4, (int) j2);
                                                                    CloseableKt.closeFinally(inputStream3, null);
                                                                    if (bounded2.length == j2) {
                                                                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bounded2);
                                                                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                                                                        if (Intrinsics.areEqual(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.auth.AndroidDelta$$ExternalSyntheticLambda0
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj2) {
                                                                                return AndroidDelta.restore$lambda$16$lambda$13$lambda$12$lambda$11(((Byte) obj2).byteValue());
                                                                            }
                                                                        }, 30, (Object) null), string)) {
                                                                            bufferedOutputStream3.write(bounded2);
                                                                            messageDigest.update(bounded2);
                                                                        }
                                                                    }
                                                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                                                } catch (Throwable th7) {
                                                                    try {
                                                                        throw th7;
                                                                    } catch (Throwable th8) {
                                                                        CloseableKt.closeFinally(inputStream3, th7);
                                                                        throw th8;
                                                                    }
                                                                }
                                                            }
                                                            long j3 = jSONObject3.getLong(str3);
                                                            if (j3 < 0 || j2 > base.length() || j3 > base.length() - j2) {
                                                                throw new IllegalArgumentException("Failed requirement.".toString());
                                                            }
                                                            randomAccessFile2.seek(j3);
                                                            long j4 = j2;
                                                            while (j4 > 0) {
                                                                check.invoke();
                                                                String str5 = str3;
                                                                int i3 = randomAccessFile2.read(bArr, 0, (int) Math.min(131072L, j4));
                                                                if (i3 <= 0) {
                                                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                                                }
                                                                bufferedOutputStream3.write(bArr, 0, i3);
                                                                messageDigest.update(bArr, 0, i3);
                                                                j4 -= (long) i3;
                                                                str3 = str5;
                                                            }
                                                            str = str3;
                                                            j += j2;
                                                            progress.invoke(Integer.valueOf((int) ((100 * j) / expectedBytes)));
                                                            jSONArray2 = jSONArray3;
                                                            check2 = check;
                                                            i = i2 + 1;
                                                            str2 = str4;
                                                            str3 = str;
                                                            zipFile2 = zipFile2;
                                                        }
                                                    }
                                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                                } catch (Throwable th9) {
                                                    th3 = th9;
                                                    try {
                                                        throw th3;
                                                    } catch (Throwable th10) {
                                                        try {
                                                            CloseableKt.closeFinally(bufferedOutputStream2, th3);
                                                            throw th10;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            th2 = th;
                                                            output2 = zipFile3;
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                            }
                                            Unit unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(bufferedOutputStream2, null);
                                            Unit unit2 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(randomAccessFile, null);
                                            if (j == expectedBytes) {
                                                byte[] bArrDigest2 = messageDigest.digest();
                                                Intrinsics.checkNotNullExpressionValue(bArrDigest2, "digest(...)");
                                                if (StringsKt.equals(ArraysKt.joinToString$default(bArrDigest2, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.auth.AndroidDelta$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj2) {
                                                        return AndroidDelta.restore$lambda$16$lambda$14(((Byte) obj2).byteValue());
                                                    }
                                                }, 30, (Object) null), expectedHash, true)) {
                                                    try {
                                                        Unit unit3 = Unit.INSTANCE;
                                                        try {
                                                            CloseableKt.closeFinally(zipFile3, null);
                                                            return;
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                            z = true;
                                                            if (!z) {
                                                                output.delete();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th13) {
                                                        r2 = zipFile3;
                                                        z = true;
                                                        th = th13;
                                                        throw th;
                                                    }
                                                }
                                            }
                                            throw new IllegalArgumentException("更新文件校验失败，请使用完整安装包".toString());
                                        } catch (Throwable th14) {
                                            th3 = th14;
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        zipFile3 = zipFile3;
                                    }
                                } catch (Throwable th16) {
                                    output2 = zipFile3;
                                    try {
                                        throw th16;
                                    } catch (Throwable th17) {
                                        CloseableKt.closeFinally(inputStream, th16);
                                        throw th17;
                                    }
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                output2 = zipFile3;
                                th = th;
                                r3 = output2;
                            }
                            z = false;
                            r2 = r3;
                            try {
                                throw th;
                            } catch (Throwable th19) {
                                try {
                                    CloseableKt.closeFinally(r2, th);
                                    throw th19;
                                } catch (Throwable th20) {
                                    th = th20;
                                    if (!z) {
                                        output.delete();
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            th = th;
                            r3 = output2;
                            z = false;
                            r2 = r3;
                            throw th;
                        }
                    } catch (Throwable th22) {
                        th = th22;
                        output2 = zipFile;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    z = false;
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    static final CharSequence restore$lambda$16$lambda$13$lambda$12$lambda$11(byte b) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    static final CharSequence restore$lambda$16$lambda$14(byte b) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
