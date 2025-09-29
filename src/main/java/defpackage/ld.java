package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;

/* loaded from: classes.dex */
public class ld implements zf1, vf1 {
    public static final BigDecimal a = BigDecimal.valueOf(-9007199254740991L);
    public static final BigDecimal b = BigDecimal.valueOf(9007199254740991L);
    public static final ld c = new ld();

    public static Object e(r00 r00Var) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 2) {
            BigDecimal bigDecimalP = qu0Var.p();
            qu0Var.o(16);
            return bigDecimalP;
        }
        if (qu0Var.A() == 3) {
            BigDecimal bigDecimalP2 = qu0Var.p();
            qu0Var.o(16);
            return bigDecimalP2;
        }
        Object objU = r00Var.u();
        if (objU == null) {
            return null;
        }
        return bh2.i(objU);
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullNumberAsZero);
            return;
        }
        BigDecimal bigDecimal = (BigDecimal) obj;
        int iScale = bigDecimal.scale();
        String string = (!d22.b(i, c22Var.c, d22.WriteBigDecimalAsPlain) || iScale < -100 || iScale >= 100) ? bigDecimal.toString() : bigDecimal.toPlainString();
        if (iScale == 0 && string.length() >= 16 && d22.b(i, c22Var.c, d22.BrowserCompatible) && (bigDecimal.compareTo(a) < 0 || bigDecimal.compareTo(b) > 0)) {
            c22Var.G(string);
            return;
        }
        c22Var.write(string);
        if (c22Var.i(d22.WriteClassName) && type != BigDecimal.class && bigDecimal.scale() == 0) {
            c22Var.write(46);
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        try {
            return e(r00Var);
        } catch (Exception e) {
            throw new ou0("parseDecimal error, field : " + obj, e);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }
}
