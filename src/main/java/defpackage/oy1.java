package defpackage;

import defpackage.my1;

/* loaded from: classes2.dex */
public abstract class oy1 {
    public static final Object a(Throwable th) {
        rt0.f(th, "exception");
        return new my1.b(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof my1.b) {
            throw ((my1.b) obj).a;
        }
    }
}
