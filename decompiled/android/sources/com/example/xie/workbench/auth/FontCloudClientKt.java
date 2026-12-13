package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontCloudClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m444d2 = {"aiFontGenerationsRemaining", "", "entitlement", "Lorg/json/JSONObject;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontCloudClientKt {
    public static final int aiFontGenerationsRemaining(JSONObject entitlement) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        return RangesKt.coerceAtLeast(entitlement.getInt("totalAvailable"), 0);
    }
}
