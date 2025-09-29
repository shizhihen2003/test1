package defpackage;

import com.facebook.common.callercontext.ContextChain;
import defpackage.m32;
import defpackage.zy0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class ik0 {
    public static final zy0.a a = zy0.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    public static final zy0.a b = zy0.a.a(ContextChain.TAG_PRODUCT, "k");
    public static final zy0.a c = zy0.a.a("n", "v");

    public static gk0 a(zy0 zy0Var, w41 w41Var) {
        String str;
        u4 u4Var;
        ArrayList arrayList = new ArrayList();
        float fK = 0.0f;
        String strN = null;
        jk0 jk0Var = null;
        u4 u4VarG = null;
        y4 y4VarI = null;
        y4 y4VarI2 = null;
        t4 t4VarE = null;
        m32.b bVar = null;
        m32.c cVar = null;
        t4 t4Var = null;
        boolean zI = false;
        v4 v4Var = null;
        while (zy0Var.h()) {
            switch (zy0Var.r(a)) {
                case 0:
                    strN = zy0Var.n();
                    continue;
                case 1:
                    str = strN;
                    zy0Var.d();
                    int iL = -1;
                    while (zy0Var.h()) {
                        int iR = zy0Var.r(b);
                        if (iR != 0) {
                            u4Var = u4VarG;
                            if (iR != 1) {
                                zy0Var.s();
                                zy0Var.t();
                            } else {
                                u4VarG = i5.g(zy0Var, w41Var, iL);
                            }
                        } else {
                            u4Var = u4VarG;
                            iL = zy0Var.l();
                        }
                        u4VarG = u4Var;
                    }
                    zy0Var.f();
                    break;
                case 2:
                    v4Var = i5.h(zy0Var, w41Var);
                    continue;
                case 3:
                    str = strN;
                    jk0Var = zy0Var.l() == 1 ? jk0.LINEAR : jk0.RADIAL;
                    break;
                case 4:
                    y4VarI = i5.i(zy0Var, w41Var);
                    continue;
                case 5:
                    y4VarI2 = i5.i(zy0Var, w41Var);
                    continue;
                case 6:
                    t4VarE = i5.e(zy0Var, w41Var);
                    continue;
                case 7:
                    str = strN;
                    bVar = m32.b.values()[zy0Var.l() - 1];
                    break;
                case 8:
                    str = strN;
                    cVar = m32.c.values()[zy0Var.l() - 1];
                    break;
                case 9:
                    str = strN;
                    fK = (float) zy0Var.k();
                    break;
                case 10:
                    zI = zy0Var.i();
                    continue;
                case 11:
                    zy0Var.b();
                    while (zy0Var.h()) {
                        zy0Var.d();
                        String strN2 = null;
                        t4 t4VarE2 = null;
                        while (zy0Var.h()) {
                            int iR2 = zy0Var.r(c);
                            if (iR2 != 0) {
                                t4 t4Var2 = t4Var;
                                if (iR2 != 1) {
                                    zy0Var.s();
                                    zy0Var.t();
                                } else {
                                    t4VarE2 = i5.e(zy0Var, w41Var);
                                }
                                t4Var = t4Var2;
                            } else {
                                strN2 = zy0Var.n();
                            }
                        }
                        t4 t4Var3 = t4Var;
                        zy0Var.f();
                        if (strN2.equals("o")) {
                            t4Var = t4VarE2;
                        } else {
                            if (strN2.equals("d") || strN2.equals("g")) {
                                w41Var.u(true);
                                arrayList.add(t4VarE2);
                            }
                            t4Var = t4Var3;
                        }
                    }
                    t4 t4Var4 = t4Var;
                    zy0Var.e();
                    if (arrayList.size() == 1) {
                        arrayList.add((t4) arrayList.get(0));
                    }
                    t4Var = t4Var4;
                    continue;
                    break;
                default:
                    zy0Var.s();
                    zy0Var.t();
                    continue;
            }
            strN = str;
        }
        String str2 = strN;
        if (v4Var == null) {
            v4Var = new v4(Collections.singletonList(new h01(100)));
        }
        return new gk0(str2, jk0Var, u4VarG, v4Var, y4VarI, y4VarI2, t4VarE, bVar, cVar, fK, arrayList, t4Var, zI);
    }
}
