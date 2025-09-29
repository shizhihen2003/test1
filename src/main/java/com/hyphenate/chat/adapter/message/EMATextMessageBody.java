package com.hyphenate.chat.adapter.message;

/* loaded from: classes2.dex */
public class EMATextMessageBody extends EMAMessageBody {
    private EMATextMessageBody() {
        nativeInit("");
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public native void nativeFinalize();

    public native void nativeInit(EMATextMessageBody eMATextMessageBody);

    public native void nativeInit(String str);

    public native void nativeSetText(String str);

    public native String nativeText();

    public void setText(String str) {
        nativeSetText(str);
    }

    public String text() {
        return nativeText();
    }

    public EMATextMessageBody(EMATextMessageBody eMATextMessageBody) {
        nativeInit(eMATextMessageBody);
    }

    public EMATextMessageBody(String str) {
        nativeInit(str);
    }
}
