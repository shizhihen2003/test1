package com.hyphenate.chat.adapter;

/* loaded from: classes2.dex */
public abstract class EMACallConferenceListener extends EMABase {
    public EMACallConferenceListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public native void nativeFinalize();

    public native void nativeInit();

    public void onReceiveInvite(String str, String str2, String str3) {
    }
}
