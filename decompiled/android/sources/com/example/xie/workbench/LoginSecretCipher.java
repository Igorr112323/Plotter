package com.example.xie.workbench;

import kotlin.Metadata;

/* JADX INFO: compiled from: LoginPreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/LoginSecretCipher;", "", "encrypt", "", "plainText", "", "decrypt", "encoded", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface LoginSecretCipher {
    byte[] decrypt(String encoded);

    String encrypt(byte[] plainText);
}
