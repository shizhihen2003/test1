package defpackage;

import defpackage.zy0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class g32 {
    public static final zy0.a a = zy0.a.a("nm", "hd", "it");

    public static f32 a(zy0 zy0Var, w41 w41Var) {
        ArrayList arrayList = new ArrayList();
        String strN = null;
        boolean zI = false;
        while (zy0Var.h()) {
            int iR = zy0Var.r(a);
            if (iR == 0) {
                strN = zy0Var.n();
            } else if (iR == 1) {
                zI = zy0Var.i();
            } else if (iR != 2) {
                zy0Var.t();
            } else {
                zy0Var.b();
                while (zy0Var.h()) {
                    uw uwVarA = vw.a(zy0Var, w41Var);
                    if (uwVarA != null) {
                        arrayList.add(uwVarA);
                    }
                }
                zy0Var.e();
            }
        }
        return new f32(strN, arrayList, zI);
    }
}
