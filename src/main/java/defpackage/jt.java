package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class jt implements zf1, vf1 {
    public static final jt a = new jt();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullListAsEmpty);
            return;
        }
        d22 d22Var = d22.WriteClassName;
        Type typeU = (c22Var.i(d22Var) || d22.c(i, d22Var)) ? bh2.U(type) : null;
        Collection collection = (Collection) obj;
        x12 x12Var = ev0Var.r;
        int i2 = 0;
        ev0Var.u(x12Var, obj, obj2, 0);
        if (c22Var.i(d22Var)) {
            if (HashSet.class.isAssignableFrom(collection.getClass())) {
                c22Var.append("Set");
            } else if (TreeSet.class == collection.getClass()) {
                c22Var.append("TreeSet");
            }
        }
        try {
            c22Var.append('[');
            for (Object obj3 : collection) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    c22Var.append(',');
                }
                if (obj3 == null) {
                    c22Var.D();
                } else {
                    Class<?> cls = obj3.getClass();
                    if (cls == Integer.class) {
                        c22Var.A(((Integer) obj3).intValue());
                    } else if (cls == Long.class) {
                        c22Var.C(((Long) obj3).longValue());
                        if (c22Var.i(d22.WriteClassName)) {
                            c22Var.write(76);
                        }
                    } else {
                        zf1 zf1VarO = ev0Var.o(cls);
                        if (d22.c(i, d22.WriteClassName) && (zf1VarO instanceof mv0)) {
                            ((mv0) zf1VarO).v(ev0Var, obj3, Integer.valueOf(i2), typeU, i);
                        } else {
                            zf1VarO.a(ev0Var, obj3, Integer.valueOf(i2), typeU, i);
                        }
                    }
                }
                i2 = i3;
            }
            c22Var.append(']');
            ev0Var.r = x12Var;
        } catch (Throwable th) {
            ev0Var.r = x12Var;
            throw th;
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        if (r00Var.f.A() == 8) {
            r00Var.f.o(16);
            return null;
        }
        if (type == ku0.class) {
            ku0 ku0Var = new ku0();
            r00Var.B(ku0Var);
            return ku0Var;
        }
        Collection collectionG = bh2.G(type);
        r00Var.A(bh2.U(type), collectionG, obj);
        return collectionG;
    }

    @Override // defpackage.vf1
    public int c() {
        return 14;
    }
}
