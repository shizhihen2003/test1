package defpackage;

import cn.leancloud.im.v2.Conversation;
import defpackage.m32;
import defpackage.zy0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class n32 {
    public static final zy0.a a = zy0.a.a("nm", Conversation.CREATOR, "w", "o", "lc", "lj", "ml", "hd", "d");
    public static final zy0.a b = zy0.a.a("n", "v");

    public static m32 a(zy0 zy0Var, w41 w41Var) {
        t4 t4VarE;
        ArrayList arrayList = new ArrayList();
        float fK = 0.0f;
        boolean zI = false;
        String strN = null;
        t4 t4Var = null;
        s4 s4VarC = null;
        t4 t4VarE2 = null;
        v4 v4Var = null;
        m32.b bVar = null;
        m32.c cVar = null;
        while (zy0Var.h()) {
            switch (zy0Var.r(a)) {
                case 0:
                    strN = zy0Var.n();
                    break;
                case 1:
                    s4VarC = i5.c(zy0Var, w41Var);
                    break;
                case 2:
                    t4VarE2 = i5.e(zy0Var, w41Var);
                    break;
                case 3:
                    v4Var = i5.h(zy0Var, w41Var);
                    break;
                case 4:
                    bVar = m32.b.values()[zy0Var.l() - 1];
                    break;
                case 5:
                    cVar = m32.c.values()[zy0Var.l() - 1];
                    break;
                case 6:
                    fK = (float) zy0Var.k();
                    break;
                case 7:
                    zI = zy0Var.i();
                    break;
                case 8:
                    zy0Var.b();
                    while (zy0Var.h()) {
                        zy0Var.d();
                        String strN2 = null;
                        t4VarE = null;
                        while (zy0Var.h()) {
                            int iR = zy0Var.r(b);
                            if (iR == 0) {
                                strN2 = zy0Var.n();
                            } else if (iR != 1) {
                                zy0Var.s();
                                zy0Var.t();
                            } else {
                                t4VarE = i5.e(zy0Var, w41Var);
                            }
                        }
                        zy0Var.f();
                        strN2.hashCode();
                        switch (strN2) {
                            case "d":
                            case "g":
                                w41Var.u(true);
                                arrayList.add(t4VarE);
                                break;
                            case "o":
                                t4Var = t4VarE;
                                break;
                        }
                    }
                    zy0Var.e();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add((t4) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    zy0Var.t();
                    break;
            }
        }
        if (v4Var == null) {
            v4Var = new v4(Collections.singletonList(new h01(100)));
        }
        if (bVar == null) {
            bVar = m32.b.BUTT;
        }
        if (cVar == null) {
            cVar = m32.c.MITER;
        }
        return new m32(strN, t4Var, arrayList, s4VarC, v4Var, t4VarE2, bVar, cVar, fK, zI);
    }
}
