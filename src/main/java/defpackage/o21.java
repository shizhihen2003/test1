package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public final class o21 implements zf1 {
    public static final o21 a = new o21();

    @Override // defpackage.zf1
    public final void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        int i2;
        Object obj3;
        boolean z;
        char c;
        c22 c22Var = ev0Var.k;
        d22 d22Var = d22.WriteClassName;
        boolean z2 = c22Var.i(d22Var) || d22.c(i, d22Var);
        c22 c22Var2 = ev0Var.k;
        Type typeU = z2 ? bh2.U(type) : null;
        if (obj == null) {
            c22Var2.F(d22.WriteNullListAsEmpty);
            return;
        }
        List list = (List) obj;
        if (list.size() == 0) {
            c22Var2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        x12 x12Var = ev0Var.r;
        ev0Var.u(x12Var, obj, obj2, 0);
        try {
            char c2 = ',';
            if (c22Var2.i(d22.PrettyFormat)) {
                c22Var2.append('[');
                ev0Var.q();
                int i3 = 0;
                for (Object obj4 : list) {
                    if (i3 != 0) {
                        c22Var2.append(c2);
                    }
                    ev0Var.t();
                    if (obj4 == null) {
                        c = c2;
                        ev0Var.k.D();
                    } else if (ev0Var.i(obj4)) {
                        ev0Var.A(obj4);
                        c = c2;
                    } else {
                        zf1 zf1VarO = ev0Var.o(obj4.getClass());
                        c = c2;
                        ev0Var.r = new x12(x12Var, obj, obj2, 0, 0);
                        zf1VarO.a(ev0Var, obj4, Integer.valueOf(i3), typeU, i);
                    }
                    i3++;
                    c2 = c;
                }
                ev0Var.j();
                ev0Var.t();
                c22Var2.append(']');
                ev0Var.r = x12Var;
                return;
            }
            char c3 = ',';
            c22Var2.append('[');
            int size = list.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj5 = list.get(i4);
                if (i4 != 0) {
                    c22Var2.append(c3);
                }
                if (obj5 == null) {
                    c22Var2.append("null");
                } else {
                    Class<?> cls = obj5.getClass();
                    if (cls == Integer.class) {
                        c22Var2.A(((Integer) obj5).intValue());
                    } else if (cls == Long.class) {
                        long jLongValue = ((Long) obj5).longValue();
                        if (z2) {
                            c22Var2.C(jLongValue);
                            c22Var2.write(76);
                        } else {
                            c22Var2.C(jLongValue);
                        }
                    } else if ((d22.DisableCircularReferenceDetect.a & i) != 0) {
                        i2 = i4;
                        ev0Var.o(obj5.getClass()).a(ev0Var, obj5, Integer.valueOf(i4), typeU, i);
                        z = z2;
                        i4 = i2 + 1;
                        z2 = z;
                        c3 = ',';
                    } else {
                        i2 = i4;
                        if (c22Var2.i) {
                            obj3 = obj5;
                            z = z2;
                        } else {
                            obj3 = obj5;
                            z = z2;
                            ev0Var.r = new x12(x12Var, obj, obj2, 0, 0);
                        }
                        if (ev0Var.i(obj3)) {
                            ev0Var.A(obj3);
                        } else {
                            zf1 zf1VarO2 = ev0Var.o(obj3.getClass());
                            if ((d22.WriteClassName.a & i) == 0 || !(zf1VarO2 instanceof mv0)) {
                                zf1VarO2.a(ev0Var, obj3, Integer.valueOf(i2), typeU, i);
                            } else {
                                ((mv0) zf1VarO2).v(ev0Var, obj3, Integer.valueOf(i2), typeU, i);
                            }
                        }
                        i4 = i2 + 1;
                        z2 = z;
                        c3 = ',';
                    }
                }
                i2 = i4;
                z = z2;
                i4 = i2 + 1;
                z2 = z;
                c3 = ',';
            }
            c22Var2.append(']');
            ev0Var.r = x12Var;
        } catch (Throwable th) {
            ev0Var.r = x12Var;
            throw th;
        }
    }
}
