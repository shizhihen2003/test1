package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* loaded from: classes.dex */
public class te0 implements zf1, vf1 {
    public static te0 b = new te0();
    public NumberFormat a;

    public te0() {
    }

    public static Object e(r00 r00Var) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 2) {
            String strR = qu0Var.R();
            qu0Var.o(16);
            return Float.valueOf(Float.parseFloat(strR));
        }
        if (qu0Var.A() == 3) {
            float fZ = qu0Var.z();
            qu0Var.o(16);
            return Float.valueOf(fZ);
        }
        Object objU = r00Var.u();
        if (objU == null) {
            return null;
        }
        return bh2.s(objU);
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullNumberAsZero);
            return;
        }
        float fFloatValue = ((Float) obj).floatValue();
        NumberFormat numberFormat = this.a;
        if (numberFormat != null) {
            c22Var.write(numberFormat.format(fFloatValue));
        } else {
            c22Var.y(fFloatValue, true);
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        try {
            return e(r00Var);
        } catch (Exception e) {
            throw new ou0("parseLong error, field : " + obj, e);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }

    public te0(DecimalFormat decimalFormat) {
        this.a = decimalFormat;
    }

    public te0(String str) {
        this(new DecimalFormat(str));
    }
}
