package defpackage;

import defpackage.zy0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class k01 {
    public static zy0.a a = zy0.a.a("k");

    public static List a(zy0 zy0Var, w41 w41Var, float f, mk2 mk2Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (zy0Var.p() == zy0.b.STRING) {
            w41Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        zy0Var.d();
        while (zy0Var.h()) {
            if (zy0Var.r(a) != 0) {
                zy0Var.t();
            } else if (zy0Var.p() == zy0.b.BEGIN_ARRAY) {
                zy0Var.b();
                if (zy0Var.p() == zy0.b.NUMBER) {
                    arrayList.add(j01.c(zy0Var, w41Var, f, mk2Var, false, z));
                } else {
                    while (zy0Var.h()) {
                        arrayList.add(j01.c(zy0Var, w41Var, f, mk2Var, true, z));
                    }
                }
                zy0Var.e();
            } else {
                arrayList.add(j01.c(zy0Var, w41Var, f, mk2Var, false, z));
            }
        }
        zy0Var.f();
        b(arrayList);
        return arrayList;
    }

    public static void b(List list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            h01 h01Var = (h01) list.get(i2);
            i2++;
            h01 h01Var2 = (h01) list.get(i2);
            h01Var.h = Float.valueOf(h01Var2.g);
            if (h01Var.c == null && (obj = h01Var2.b) != null) {
                h01Var.c = obj;
                if (h01Var instanceof dk1) {
                    ((dk1) h01Var).j();
                }
            }
        }
        h01 h01Var3 = (h01) list.get(i);
        if ((h01Var3.b == null || h01Var3.c == null) && list.size() > 1) {
            list.remove(h01Var3);
        }
    }
}
