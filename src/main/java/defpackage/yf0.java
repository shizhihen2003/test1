package defpackage;

import com.facebook.common.util.UriUtil;
import com.hyphenate.chat.MessageEncoder;
import defpackage.zy0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class yf0 {
    public static final zy0.a a = zy0.a.a("ch", MessageEncoder.ATTR_SIZE, "w", "style", "fFamily", UriUtil.DATA_SCHEME);
    public static final zy0.a b = zy0.a.a("shapes");

    public static xf0 a(zy0 zy0Var, w41 w41Var) {
        ArrayList arrayList = new ArrayList();
        zy0Var.d();
        double dK = 0.0d;
        String strN = null;
        String strN2 = null;
        char cCharAt = 0;
        double dK2 = 0.0d;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                cCharAt = zy0Var.n().charAt(0);
            } else if (iR == 1) {
                dK2 = zy0Var.k();
            } else if (iR == 2) {
                dK = zy0Var.k();
            } else if (iR == 3) {
                strN = zy0Var.n();
            } else if (iR == 4) {
                strN2 = zy0Var.n();
            } else if (iR != 5) {
                zy0Var.s();
                zy0Var.t();
            } else {
                zy0Var.d();
                while (zy0Var.h()) {
                    if (zy0Var.r(b) != 0) {
                        zy0Var.s();
                        zy0Var.t();
                    } else {
                        zy0Var.b();
                        while (zy0Var.h()) {
                            arrayList.add((f32) vw.a(zy0Var, w41Var));
                        }
                        zy0Var.e();
                    }
                }
                zy0Var.f();
            }
        }
        zy0Var.f();
        return new xf0(arrayList, cCharAt, dK2, dK, strN, strN2);
    }
}
