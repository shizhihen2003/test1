package okhttp3.internal.http;

import cn.leancloud.ops.BaseOperation;
import defpackage.rt0;

/* loaded from: classes2.dex */
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(String str) {
        rt0.f(str, BaseOperation.KEY_HTTP_METHOD);
        return (rt0.a(str, "GET") || rt0.a(str, "HEAD")) ? false : true;
    }

    public static final boolean requiresRequestBody(String str) {
        rt0.f(str, BaseOperation.KEY_HTTP_METHOD);
        return rt0.a(str, "POST") || rt0.a(str, "PUT") || rt0.a(str, "PATCH") || rt0.a(str, "PROPPATCH") || rt0.a(str, "REPORT");
    }

    public final boolean invalidatesCache(String str) {
        rt0.f(str, BaseOperation.KEY_HTTP_METHOD);
        return rt0.a(str, "POST") || rt0.a(str, "PATCH") || rt0.a(str, "PUT") || rt0.a(str, "DELETE") || rt0.a(str, "MOVE");
    }

    public final boolean redirectsToGet(String str) {
        rt0.f(str, BaseOperation.KEY_HTTP_METHOD);
        return !rt0.a(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(String str) {
        rt0.f(str, BaseOperation.KEY_HTTP_METHOD);
        return rt0.a(str, "PROPFIND");
    }
}
