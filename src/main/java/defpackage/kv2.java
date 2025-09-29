package defpackage;

import android.content.Context;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;

/* loaded from: classes.dex */
public abstract class kv2 {
    public static Proxy a(Context context) {
        try {
            return b(context, new URI("http://restsdk.amap.com"));
        } catch (Throwable th) {
            mw2.o(th, "pu", "gp");
            return null;
        }
    }

    public static Proxy b(Context context, URI uri) {
        Proxy proxy;
        if (c(context)) {
            try {
                List<Proxy> listSelect = ProxySelector.getDefault().select(uri);
                if (listSelect == null || listSelect.isEmpty() || (proxy = listSelect.get(0)) == null) {
                    return null;
                }
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                mw2.o(th, "pu", "gpsc");
            }
        }
        return null;
    }

    public static boolean c(Context context) {
        return bv2.L(context) == 0;
    }
}
