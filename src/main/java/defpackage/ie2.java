package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Time;

/* loaded from: classes.dex */
public class ie2 implements vf1 {
    public static final ie2 a = new ie2();

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) throws NumberFormatException {
        long timeInMillis;
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 16) {
            qu0Var.o(4);
            if (qu0Var.A() != 4) {
                throw new ou0("syntax error");
            }
            qu0Var.s(2);
            if (qu0Var.A() != 2) {
                throw new ou0("syntax error");
            }
            long jE = qu0Var.e();
            qu0Var.o(13);
            if (qu0Var.A() != 13) {
                throw new ou0("syntax error");
            }
            qu0Var.o(16);
            return new Time(jE);
        }
        Object objU = r00Var.u();
        if (objU == null) {
            return null;
        }
        if (objU instanceof Time) {
            return objU;
        }
        if (objU instanceof BigDecimal) {
            return new Time(bh2.D0((BigDecimal) objU));
        }
        if (objU instanceof Number) {
            return new Time(((Number) objU).longValue());
        }
        if (!(objU instanceof String)) {
            throw new ou0("parse error");
        }
        String str = (String) objU;
        if (str.length() == 0) {
            return null;
        }
        bv0 bv0Var = new bv0(str);
        if (bv0Var.M0()) {
            timeInMillis = bv0Var.Z().getTimeInMillis();
        } else {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt < '0' || cCharAt > '9') {
                    bv0Var.close();
                    return Time.valueOf(str);
                }
            }
            timeInMillis = Long.parseLong(str);
        }
        bv0Var.close();
        return new Time(timeInMillis);
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }
}
