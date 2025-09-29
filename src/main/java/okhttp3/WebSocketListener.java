package okhttp3;

import defpackage.rt0;
import okio.ByteString;

/* loaded from: classes2.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i, String str) {
        rt0.f(webSocket, "webSocket");
        rt0.f(str, "reason");
    }

    public void onClosing(WebSocket webSocket, int i, String str) {
        rt0.f(webSocket, "webSocket");
        rt0.f(str, "reason");
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        rt0.f(webSocket, "webSocket");
        rt0.f(th, "t");
    }

    public void onMessage(WebSocket webSocket, String str) {
        rt0.f(webSocket, "webSocket");
        rt0.f(str, "text");
    }

    public void onOpen(WebSocket webSocket, Response response) {
        rt0.f(webSocket, "webSocket");
        rt0.f(response, "response");
    }

    public void onMessage(WebSocket webSocket, ByteString byteString) {
        rt0.f(webSocket, "webSocket");
        rt0.f(byteString, "bytes");
    }
}
