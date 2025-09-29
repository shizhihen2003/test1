package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* loaded from: classes.dex */
public class k50 implements zf1 {
    public static final k50 b = new k50();
    public DecimalFormat a;

    public k50() {
        this.a = null;
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IOException {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullNumberAsZero);
            return;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
            c22Var.D();
            return;
        }
        DecimalFormat decimalFormat = this.a;
        if (decimalFormat == null) {
            c22Var.m(dDoubleValue, true);
        } else {
            c22Var.write(decimalFormat.format(dDoubleValue));
        }
    }

    public k50(DecimalFormat decimalFormat) {
        this.a = decimalFormat;
    }

    public k50(String str) {
        this(new DecimalFormat(str));
    }
}
