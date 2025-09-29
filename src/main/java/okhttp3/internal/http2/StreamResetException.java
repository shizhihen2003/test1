package okhttp3.internal.http2;

import defpackage.rt0;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamResetException(ErrorCode errorCode) {
        super(rt0.m("stream was reset: ", errorCode));
        rt0.f(errorCode, "errorCode");
        this.errorCode = errorCode;
    }
}
