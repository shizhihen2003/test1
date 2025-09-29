package defpackage;

import java.lang.reflect.Type;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class md implements zf1, vf1 {
    public static final BigInteger a = BigInteger.valueOf(-9007199254740991L);
    public static final BigInteger b = BigInteger.valueOf(9007199254740991L);
    public static final md c = new md();

    public static Object e(r00 r00Var) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() != 2) {
            Object objU = r00Var.u();
            if (objU == null) {
                return null;
            }
            return bh2.j(objU);
        }
        String strR = qu0Var.R();
        qu0Var.o(16);
        if (strR.length() <= 65535) {
            return new BigInteger(strR);
        }
        throw new ou0("decimal overflow");
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullNumberAsZero);
            return;
        }
        BigInteger bigInteger = (BigInteger) obj;
        String string = bigInteger.toString();
        if (string.length() < 16 || !d22.b(i, c22Var.c, d22.BrowserCompatible) || (bigInteger.compareTo(a) >= 0 && bigInteger.compareTo(b) <= 0)) {
            c22Var.write(string);
        } else {
            c22Var.G(string);
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        return e(r00Var);
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }
}
