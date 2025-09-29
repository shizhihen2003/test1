package com.hyphenate.chat.adapter;

/* loaded from: classes2.dex */
public class EMACallConfigs {
    public EMACallConfigs(EMACallConfigs eMACallConfigs) {
        nativeInit(eMACallConfigs);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public boolean getIsSendPushIfOffline() {
        return nativeGetIsSendPushIfOffline();
    }

    public long getVideoKbps() {
        return nativeGetVideoKbps();
    }

    public long getVideoResolutionHeight() {
        return nativeGetVideoResolutionHeight();
    }

    public long getVideoResolutionWidth() {
        return nativeGetVideoResolutionWidth();
    }

    public native void nativeFinalize();

    public native boolean nativeGetIsSendPushIfOffline();

    public native long nativeGetVideoKbps();

    public native long nativeGetVideoResolutionHeight();

    public native long nativeGetVideoResolutionWidth();

    public native void nativeInit();

    public native void nativeInit(EMACallConfigs eMACallConfigs);

    public native void nativeSetIsSendPushIfOffline(boolean z);

    public native long nativeSetVideoKbps(long j);

    public native long nativeSetVideoResolution(long j, long j2);

    public void setIsSendPushIfOffline(boolean z) {
        nativeSetIsSendPushIfOffline(z);
    }

    public void setVideoKbps(long j) {
        nativeSetVideoKbps(j);
    }

    public void setVideoResolution(long j, long j2) {
        nativeSetVideoResolution(j, j2);
    }
}
