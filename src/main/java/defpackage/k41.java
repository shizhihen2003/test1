package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class k41 implements zf1, vf1 {
    public static k41 a = new k41();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullNumberAsZero);
            return;
        }
        long jLongValue = ((Long) obj).longValue();
        c22Var.C(jLongValue);
        if (!c22Var.i(d22.WriteClassName) || jLongValue > 2147483647L || jLongValue < -2147483648L || type == Long.class || type == Long.TYPE) {
            return;
        }
        c22Var.write(76);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Long lW;
        qu0 qu0Var = r00Var.f;
        try {
            int iA = qu0Var.A();
            if (iA == 2) {
                long jE = qu0Var.e();
                qu0Var.o(16);
                lW = Long.valueOf(jE);
            } else if (iA == 3) {
                lW = Long.valueOf(bh2.D0(qu0Var.p()));
                qu0Var.o(16);
            } else {
                if (iA == 12) {
                    su0 su0Var = new su0(true);
                    r00Var.J(su0Var);
                    lW = bh2.w(su0Var);
                } else {
                    lW = bh2.w(r00Var.u());
                }
                if (lW == null) {
                    return null;
                }
            }
            return type == AtomicLong.class ? new AtomicLong(lW.longValue()) : lW;
        } catch (Exception e) {
            throw new ou0("parseLong error, field : " + obj, e);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }
}
