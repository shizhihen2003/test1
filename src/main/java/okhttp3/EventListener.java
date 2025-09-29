package okhttp3;

import com.hyphenate.chat.MessageEncoder;
import defpackage.rt0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class EventListener {
    public static final Companion Companion = new Companion(null);
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface Factory {
        EventListener create(Call call);
    }

    public void cacheConditionalHit(Call call, Response response) {
        rt0.f(call, "call");
        rt0.f(response, "cachedResponse");
    }

    public void cacheHit(Call call, Response response) {
        rt0.f(call, "call");
        rt0.f(response, "response");
    }

    public void cacheMiss(Call call) {
        rt0.f(call, "call");
    }

    public void callEnd(Call call) {
        rt0.f(call, "call");
    }

    public void callFailed(Call call, IOException iOException) {
        rt0.f(call, "call");
        rt0.f(iOException, "ioe");
    }

    public void callStart(Call call) {
        rt0.f(call, "call");
    }

    public void canceled(Call call) {
        rt0.f(call, "call");
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        rt0.f(call, "call");
        rt0.f(inetSocketAddress, "inetSocketAddress");
        rt0.f(proxy, "proxy");
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        rt0.f(call, "call");
        rt0.f(inetSocketAddress, "inetSocketAddress");
        rt0.f(proxy, "proxy");
        rt0.f(iOException, "ioe");
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        rt0.f(call, "call");
        rt0.f(inetSocketAddress, "inetSocketAddress");
        rt0.f(proxy, "proxy");
    }

    public void connectionAcquired(Call call, Connection connection) {
        rt0.f(call, "call");
        rt0.f(connection, "connection");
    }

    public void connectionReleased(Call call, Connection connection) {
        rt0.f(call, "call");
        rt0.f(connection, "connection");
    }

    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        rt0.f(call, "call");
        rt0.f(str, "domainName");
        rt0.f(list, "inetAddressList");
    }

    public void dnsStart(Call call, String str) {
        rt0.f(call, "call");
        rt0.f(str, "domainName");
    }

    public void proxySelectEnd(Call call, HttpUrl httpUrl, List<Proxy> list) {
        rt0.f(call, "call");
        rt0.f(httpUrl, MessageEncoder.ATTR_URL);
        rt0.f(list, "proxies");
    }

    public void proxySelectStart(Call call, HttpUrl httpUrl) {
        rt0.f(call, "call");
        rt0.f(httpUrl, MessageEncoder.ATTR_URL);
    }

    public void requestBodyEnd(Call call, long j) {
        rt0.f(call, "call");
    }

    public void requestBodyStart(Call call) {
        rt0.f(call, "call");
    }

    public void requestFailed(Call call, IOException iOException) {
        rt0.f(call, "call");
        rt0.f(iOException, "ioe");
    }

    public void requestHeadersEnd(Call call, Request request) {
        rt0.f(call, "call");
        rt0.f(request, "request");
    }

    public void requestHeadersStart(Call call) {
        rt0.f(call, "call");
    }

    public void responseBodyEnd(Call call, long j) {
        rt0.f(call, "call");
    }

    public void responseBodyStart(Call call) {
        rt0.f(call, "call");
    }

    public void responseFailed(Call call, IOException iOException) {
        rt0.f(call, "call");
        rt0.f(iOException, "ioe");
    }

    public void responseHeadersEnd(Call call, Response response) {
        rt0.f(call, "call");
        rt0.f(response, "response");
    }

    public void responseHeadersStart(Call call) {
        rt0.f(call, "call");
    }

    public void satisfactionFailure(Call call, Response response) {
        rt0.f(call, "call");
        rt0.f(response, "response");
    }

    public void secureConnectEnd(Call call, Handshake handshake) {
        rt0.f(call, "call");
    }

    public void secureConnectStart(Call call) {
        rt0.f(call, "call");
    }
}
