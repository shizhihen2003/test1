package defpackage;

import org.glassfish.jersey.internal.spi.AutoDiscoverable;

/* loaded from: classes.dex */
public class vb0 implements AutoDiscoverable {
    public static volatile boolean a = true;

    static {
        try {
            a = Boolean.parseBoolean(System.getProperty("fastjson.auto.discoverable", String.valueOf(a)));
        } catch (Throwable unused) {
        }
    }
}
