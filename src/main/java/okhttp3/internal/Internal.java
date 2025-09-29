package okhttp3.internal;

import cn.leancloud.im.v2.Conversation;
import com.hyphenate.chat.MessageEncoder;
import defpackage.rt0;
import javax.net.ssl.SSLSocket;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public final class Internal {
    public static final Headers.Builder addHeaderLenient(Headers.Builder builder, String str) {
        rt0.f(builder, "builder");
        rt0.f(str, "line");
        return builder.addLenient$okhttp(str);
    }

    public static final void applyConnectionSpec(ConnectionSpec connectionSpec, SSLSocket sSLSocket, boolean z) {
        rt0.f(connectionSpec, "connectionSpec");
        rt0.f(sSLSocket, "sslSocket");
        connectionSpec.apply$okhttp(sSLSocket, z);
    }

    public static final Response cacheGet(Cache cache, Request request) {
        rt0.f(cache, "cache");
        rt0.f(request, "request");
        return cache.get$okhttp(request);
    }

    public static final String cookieToString(Cookie cookie, boolean z) {
        rt0.f(cookie, "cookie");
        return cookie.toString$okhttp(z);
    }

    public static final Cookie parseCookie(long j, HttpUrl httpUrl, String str) {
        rt0.f(httpUrl, MessageEncoder.ATTR_URL);
        rt0.f(str, "setCookie");
        return Cookie.Companion.parse$okhttp(j, httpUrl, str);
    }

    public static final Headers.Builder addHeaderLenient(Headers.Builder builder, String str, String str2) {
        rt0.f(builder, "builder");
        rt0.f(str, Conversation.NAME);
        rt0.f(str2, "value");
        return builder.addLenient$okhttp(str, str2);
    }
}
