package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class qw2 {
    public static Map b = new HashMap();
    public rw2 a;

    public qw2(Context context, pw2 pw2Var) {
        try {
            this.a = new rw2(context.getApplicationContext(), pw2Var.a(), pw2Var);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized pw2 a(Class cls) {
        try {
            if (b.get(cls) == null) {
                b.put(cls, cls.newInstance());
            }
            df2.a(b.get(cls));
        } catch (Throwable th) {
            throw th;
        }
        return null;
    }

    public final List b(String str, Class cls) {
        return d(str, cls);
    }

    public final void c(Object obj, String str) {
        throw null;
    }

    public final List d(String str, Class cls) {
        throw null;
    }
}
