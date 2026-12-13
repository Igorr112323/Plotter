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

/* compiled from: SessionLogBuffer.kt */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/MachineLogClassifier;", "", "<init>", "()V", "isException", "", "message", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MachineLogClassifier {
    public static final int $stable = 0;
    public static final MachineLogClassifier INSTANCE = new MachineLogClassifier();

    private MachineLogClassifier() {
    }

    public final boolean isException(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String obj = StringsKt.trim((CharSequence) message).toString();
        if (obj.length() == 0 || StringsKt.startsWith$default(obj, ">>", false, 2, (Object) null)) {
            return false;
        }
        if (StringsKt.startsWith$default(obj, "<<", false, 2, (Object) null)) {
            obj = StringsKt.trimStart((CharSequence) StringsKt.drop(obj, 2)).toString();
        }
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"error:", "ALARM:", "SERIAL_ERROR ", "SERIAL_EXCEPTION ", "SERIAL_MOTION_STALLED ", "SERIAL_PIN event=Break", "Discard input skipped:"});
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                if (StringsKt.startsWith(obj, (String) it.next(), true)) {
                    return true;
                }
            }
        }
        String str = obj;
        if (StringsKt.startsWith$default((CharSequence) str, Typography.less, false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str, Typography.greater, false, 2, (Object) null)) {
            String substring = obj.substring(1, StringsKt.getLastIndex(str));
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            List split$default = StringsKt.split$default((CharSequence) substring, new char[]{'|'}, false, 0, 6, (Object) null);
            String substringBefore$default = StringsKt.substringBefore$default((String) CollectionsKt.first(split$default), ':', (String) null, 2, (Object) null);
            List listOf2 = CollectionsKt.listOf((Object[]) new String[]{"Alarm", "StopLock", "Door"});
            if (!(listOf2 instanceof Collection) || !listOf2.isEmpty()) {
                Iterator it2 = listOf2.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.equals(substringBefore$default, (String) it2.next(), true)) {
                        break;
                    }
                }
            }
            List<String> list = split$default;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str2 : list) {
                    if (!StringsKt.equals(str2, "StopLock:1", true) && !StringsKt.equals(str2, "RXFault:1", true)) {
                    }
                    return true;
                }
            }
            return false;
        }
        if (StringsKt.startsWith(obj, "[MSG:", true)) {
            List listOf3 = CollectionsKt.listOf((Object[]) new String[]{"no error", "alarm cleared", "fault cleared"});
            if (!(listOf3 instanceof Collection) || !listOf3.isEmpty()) {
                Iterator it3 = listOf3.iterator();
                while (it3.hasNext()) {
                    if (StringsKt.contains((CharSequence) str, (CharSequence) it3.next(), true)) {
                        break;
                    }
                }
            }
            List listOf4 = CollectionsKt.listOf((Object[]) new String[]{"error", NotificationCompat.CATEGORY_ALARM, "fault"});
            if ((listOf4 instanceof Collection) && listOf4.isEmpty()) {
                return false;
            }
            Iterator it4 = listOf4.iterator();
            while (it4.hasNext()) {
                if (StringsKt.contains((CharSequence) str, (CharSequence) it4.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }
}
