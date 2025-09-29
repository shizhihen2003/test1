package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public class wv2 {
    public static wv2 c;
    public final Context a;
    public final String b = dw2.d(mv2.u("RYW1hcF9kZXZpY2VfYWRpdQ"));

    public wv2(Context context) {
        this.a = context.getApplicationContext();
    }

    public static wv2 a(Context context) {
        if (c == null) {
            synchronized (wv2.class) {
                try {
                    if (c == null) {
                        c = new wv2(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final synchronized void b() {
        try {
            if (bv2.y() == null) {
                bv2.q(aw2.a());
            }
        } catch (Throwable unused) {
        }
    }

    public final void c(String str) {
        xv2.b(this.a).d(this.b);
        xv2.b(this.a).g(str);
    }
}
