package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class mt0 implements zf1, vf1 {
    public static mt0 a = new mt0();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        Number number = (Number) obj;
        if (number == null) {
            c22Var.F(d22.WriteNullNumberAsZero);
            return;
        }
        if (obj instanceof Long) {
            c22Var.C(number.longValue());
        } else {
            c22Var.A(number.intValue());
        }
        if (c22Var.i(d22.WriteClassName)) {
            Class<?> cls = number.getClass();
            if (cls == Byte.class) {
                c22Var.write(66);
            } else if (cls == Short.class) {
                c22Var.write(83);
            }
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Integer numT;
        qu0 qu0Var = r00Var.f;
        int iA = qu0Var.A();
        if (iA == 8) {
            qu0Var.o(16);
            return null;
        }
        try {
            if (iA == 2) {
                int iL = qu0Var.l();
                qu0Var.o(16);
                numT = Integer.valueOf(iL);
            } else if (iA == 3) {
                numT = Integer.valueOf(bh2.k0(qu0Var.p()));
                qu0Var.o(16);
            } else if (iA == 12) {
                su0 su0Var = new su0(true);
                r00Var.J(su0Var);
                numT = bh2.t(su0Var);
            } else {
                numT = bh2.t(r00Var.u());
            }
            obj = AtomicInteger.class;
            return type == obj ? new AtomicInteger(numT.intValue()) : numT;
        } catch (Exception e) {
            String str = "parseInt error";
            if (obj != null) {
                str = "parseInt error, field : " + obj;
            }
            throw new ou0(str, e);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }
}
