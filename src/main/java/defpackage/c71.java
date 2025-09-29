package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* loaded from: classes2.dex */
public final class c71 {
    public static final c71 a;
    public static final boolean b = false;
    public static final a71 c;

    static {
        c71 c71Var = new c71();
        a = c71Var;
        bb2.e("kotlinx.coroutines.fast.service.loader", true);
        c = c71Var.a();
    }

    public final a71 a() {
        Object next;
        a71 a71VarE;
        try {
            List listC = b ? ac0.a.c() : v12.p(t12.c(ServiceLoader.load(b71.class, b71.class.getClassLoader()).iterator()));
            Iterator it = listC.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((b71) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((b71) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            b71 b71Var = (b71) next;
            return (b71Var == null || (a71VarE = d71.e(b71Var, listC)) == null) ? d71.b(null, null, 3, null) : a71VarE;
        } catch (Throwable th) {
            return d71.b(th, null, 2, null);
        }
    }
}
