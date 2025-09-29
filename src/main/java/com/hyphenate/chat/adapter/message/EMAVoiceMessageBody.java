package com.hyphenate.chat.adapter.message;

import android.net.Uri;
import com.hyphenate.util.UriUtils;

/* loaded from: classes2.dex */
public class EMAVoiceMessageBody extends EMAFileMessageBody {
    private EMAVoiceMessageBody() {
        super("", 4);
        nativeInit("", 0);
    }

    public int duration() {
        return nativeDuration();
    }

    @Override // com.hyphenate.chat.adapter.message.EMAFileMessageBody
    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public native int nativeDuration();

    @Override // com.hyphenate.chat.adapter.message.EMAFileMessageBody
    public native void nativeFinalize();

    public native void nativeInit(EMAVoiceMessageBody eMAVoiceMessageBody);

    @Override // com.hyphenate.chat.adapter.message.EMAFileMessageBody
    public native void nativeInit(String str, int i);

    public native void nativeSetDuration(int i);

    public void setDuration(int i) {
        nativeSetDuration(i);
    }

    public EMAVoiceMessageBody(Uri uri, int i) {
        super(uri, 4);
        nativeInit(uri != null ? uri.toString() : "", i);
    }

    public EMAVoiceMessageBody(EMAVoiceMessageBody eMAVoiceMessageBody) {
        super("", 4);
        nativeInit(eMAVoiceMessageBody);
    }

    @Deprecated
    public EMAVoiceMessageBody(String str, int i) {
        this(UriUtils.getLocalUriFromString(str), i);
    }
}
