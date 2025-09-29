package okhttp3;

import com.hyphenate.chat.MessageEncoder;
import defpackage.k81;
import defpackage.l81;
import defpackage.nt;
import defpackage.rt0;
import defpackage.tg2;
import defpackage.z72;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;

/* loaded from: classes2.dex */
public final class JavaNetCookieJar implements CookieJar {
    private final CookieHandler cookieHandler;

    public JavaNetCookieJar(CookieHandler cookieHandler) {
        rt0.f(cookieHandler, "cookieHandler");
        this.cookieHandler = cookieHandler;
    }

    private final List<Cookie> decodeHeaderAsJavaNetCookies(HttpUrl httpUrl, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i = 0;
        while (i < length) {
            int iDelimiterOffset = Util.delimiterOffset(str, ";,", i, length);
            int iDelimiterOffset2 = Util.delimiterOffset(str, '=', i, iDelimiterOffset);
            String strTrimSubstring = Util.trimSubstring(str, i, iDelimiterOffset2);
            if (!z72.B(strTrimSubstring, "$", false, 2, null)) {
                String strTrimSubstring2 = iDelimiterOffset2 < iDelimiterOffset ? Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset) : "";
                if (z72.B(strTrimSubstring2, "\"", false, 2, null) && z72.n(strTrimSubstring2, "\"", false, 2, null)) {
                    strTrimSubstring2 = strTrimSubstring2.substring(1, strTrimSubstring2.length() - 1);
                    rt0.e(strTrimSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(new Cookie.Builder().name(strTrimSubstring).value(strTrimSubstring2).domain(httpUrl.host()).build());
            }
            i = iDelimiterOffset + 1;
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl httpUrl) throws IOException {
        rt0.f(httpUrl, MessageEncoder.ATTR_URL);
        try {
            Map<String, List<String>> map = this.cookieHandler.get(httpUrl.uri(), l81.d());
            rt0.e(map, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (z72.o("Cookie", key, true) || z72.o("Cookie2", key, true)) {
                    rt0.e(value, "value");
                    if (!value.isEmpty()) {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            rt0.e(str, "header");
                            arrayList.addAll(decodeHeaderAsJavaNetCookies(httpUrl, str));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return nt.g();
            }
            List<Cookie> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            rt0.e(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        } catch (IOException e) {
            Platform platform = Platform.Companion.get();
            StringBuilder sb = new StringBuilder();
            sb.append("Loading cookies failed for ");
            HttpUrl httpUrlResolve = httpUrl.resolve("/...");
            rt0.c(httpUrlResolve);
            sb.append(httpUrlResolve);
            platform.log(sb.toString(), 5, e);
            return nt.g();
        }
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) throws IOException {
        rt0.f(httpUrl, MessageEncoder.ATTR_URL);
        rt0.f(list, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator<Cookie> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Internal.cookieToString(it.next(), true));
        }
        try {
            this.cookieHandler.put(httpUrl.uri(), k81.b(tg2.a("Set-Cookie", arrayList)));
        } catch (IOException e) {
            Platform platform = Platform.Companion.get();
            StringBuilder sb = new StringBuilder();
            sb.append("Saving cookies failed for ");
            HttpUrl httpUrlResolve = httpUrl.resolve("/...");
            rt0.c(httpUrlResolve);
            sb.append(httpUrlResolve);
            platform.log(sb.toString(), 5, e);
        }
    }
}
