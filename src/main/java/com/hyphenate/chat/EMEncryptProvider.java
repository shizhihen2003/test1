package com.hyphenate.chat;

/* loaded from: classes2.dex */
interface EMEncryptProvider {
    byte[] decrypt(byte[] bArr, String str);

    byte[] encrypt(byte[] bArr, String str);
}
