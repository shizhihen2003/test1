package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public class sf1 implements vf1 {
    public static final sf1 a = new sf1();

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 2) {
            if (type == Double.TYPE || type == Double.class) {
                String strR = qu0Var.R();
                qu0Var.o(16);
                return Double.valueOf(Double.parseDouble(strR));
            }
            long jE = qu0Var.e();
            qu0Var.o(16);
            if (type == Short.TYPE || type == Short.class) {
                if (jE <= 32767 && jE >= -32768) {
                    return Short.valueOf((short) jE);
                }
                throw new ou0("short overflow : " + jE);
            }
            if (type != Byte.TYPE && type != Byte.class) {
                return (jE < -2147483648L || jE > 2147483647L) ? Long.valueOf(jE) : Integer.valueOf((int) jE);
            }
            if (jE <= 127 && jE >= -128) {
                return Byte.valueOf((byte) jE);
            }
            throw new ou0("short overflow : " + jE);
        }
        if (qu0Var.A() == 3) {
            if (type == Double.TYPE || type == Double.class) {
                String strR2 = qu0Var.R();
                qu0Var.o(16);
                return Double.valueOf(Double.parseDouble(strR2));
            }
            if (type == Short.TYPE || type == Short.class) {
                BigDecimal bigDecimalP = qu0Var.p();
                qu0Var.o(16);
                return Short.valueOf(bh2.M0(bigDecimalP));
            }
            if (type == Byte.TYPE || type == Byte.class) {
                BigDecimal bigDecimalP2 = qu0Var.p();
                qu0Var.o(16);
                return Byte.valueOf(bh2.e(bigDecimalP2));
            }
            BigDecimal bigDecimalP3 = qu0Var.p();
            qu0Var.o(16);
            return qu0Var.B(cc0.UseBigDecimal) ? bigDecimalP3 : Double.valueOf(bigDecimalP3.doubleValue());
        }
        if (qu0Var.A() == 18 && "NaN".equals(qu0Var.t())) {
            qu0Var.i();
            if (type == Double.class) {
                return Double.valueOf(Double.NaN);
            }
            if (type == Float.class) {
                return Float.valueOf(Float.NaN);
            }
            return null;
        }
        Object objU = r00Var.u();
        if (objU == null) {
            return null;
        }
        if (type == Double.TYPE || type == Double.class) {
            try {
                return bh2.q(objU);
            } catch (Exception e) {
                throw new ou0("parseDouble error, field : " + obj, e);
            }
        }
        if (type == Short.TYPE || type == Short.class) {
            try {
                return bh2.x(objU);
            } catch (Exception e2) {
                throw new ou0("parseShort error, field : " + obj, e2);
            }
        }
        if (type != Byte.TYPE && type != Byte.class) {
            return bh2.i(objU);
        }
        try {
            return bh2.l(objU);
        } catch (Exception e3) {
            throw new ou0("parseByte error, field : " + obj, e3);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }
}
