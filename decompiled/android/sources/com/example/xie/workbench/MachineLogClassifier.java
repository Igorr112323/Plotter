package com.example.xie.workbench;

import androidx.core.app.NotificationCompat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: SessionLogBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/MachineLogClassifier;", "", "<init>", "()V", "isException", "", "message", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MachineLogClassifier {
    public static final int $stable = 0;
    public static final MachineLogClassifier INSTANCE = new MachineLogClassifier();

    private MachineLogClassifier() {
    }

    /* JADX WARN: Code duplicated, block: B:45:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:2: B:70:0x019c->B:85:?, LOOP_END, SYNTHETIC] */
    public final boolean isException(String message) {
        List listListOf;
        Iterator it;
        List<String> list;
        Intrinsics.checkNotNullParameter(message, "message");
        String string = StringsKt.trim((CharSequence) message).toString();
        if (string.length() == 0 || StringsKt.startsWith$default(string, ">>", false, 2, (Object) null)) {
            return false;
        }
        if (StringsKt.startsWith$default(string, "<<", false, 2, (Object) null)) {
            string = StringsKt.trimStart((CharSequence) StringsKt.drop(string, 2)).toString();
        }
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"error:", "ALARM:", "SERIAL_ERROR ", "SERIAL_EXCEPTION ", "SERIAL_MOTION_STALLED ", "SERIAL_PIN event=Break", "Discard input skipped:"});
        if (!(listListOf2 instanceof Collection) || !listListOf2.isEmpty()) {
            Iterator it2 = listListOf2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.startsWith(string, (String) it2.next(), true)) {
                    return true;
                }
            }
        }
        String str = string;
        if (StringsKt.startsWith$default((CharSequence) str, Typography.less, false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str, Typography.greater, false, 2, (Object) null)) {
            String strSubstring = string.substring(1, StringsKt.getLastIndex(str));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new char[]{'|'}, false, 0, 6, (Object) null);
            String strSubstringBefore$default = StringsKt.substringBefore$default((String) CollectionsKt.first(listSplit$default), ':', (String) null, 2, (Object) null);
            List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{"Alarm", "StopLock", "Door"});
            if ((listListOf3 instanceof Collection) && listListOf3.isEmpty()) {
                list = listSplit$default;
                if (list instanceof Collection) {
                }
                for (String str2 : list) {
                    if (!StringsKt.equals(str2, "StopLock:1", true)) {
                    }
                }
                return false;
            }
            Iterator it3 = listListOf3.iterator();
            while (it3.hasNext()) {
                if (StringsKt.equals(strSubstringBefore$default, (String) it3.next(), true)) {
                }
            }
            list = listSplit$default;
            if ((list instanceof Collection) || !list.isEmpty()) {
                while (r12.hasNext()) {
                    if (!StringsKt.equals(str2, "StopLock:1", true) || StringsKt.equals(str2, "RXFault:1", true)) {
                    }
                }
            }
            return false;
            return true;
        }
        if (StringsKt.startsWith(string, "[MSG:", true)) {
            List listListOf4 = CollectionsKt.listOf((Object[]) new String[]{"no error", "alarm cleared", "fault cleared"});
            if ((listListOf4 instanceof Collection) && listListOf4.isEmpty()) {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"error", NotificationCompat.CATEGORY_ALARM, "fault"});
                if (!(listListOf instanceof Collection)) {
                }
                it = listListOf.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains((CharSequence) str, (CharSequence) it.next(), true)) {
                        return true;
                    }
                }
            } else {
                Iterator it4 = listListOf4.iterator();
                while (it4.hasNext()) {
                    if (StringsKt.contains((CharSequence) str, (CharSequence) it4.next(), true)) {
                    }
                }
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"error", NotificationCompat.CATEGORY_ALARM, "fault"});
                if (!(listListOf instanceof Collection) && listListOf.isEmpty()) {
                    return false;
                }
                it = listListOf.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains((CharSequence) str, (CharSequence) it.next(), true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
