package defpackage;

import android.graphics.Rect;
import com.facebook.common.callercontext.ContextChain;
import defpackage.v01;
import defpackage.zy0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class h51 {
    public static final zy0.a a = zy0.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static zy0.a b = zy0.a.a("id", "layers", "w", "h", ContextChain.TAG_PRODUCT, "u");
    public static final zy0.a c = zy0.a.a("list");
    public static final zy0.a d = zy0.a.a("cm", "tm", "dr");

    public static w41 a(zy0 zy0Var) {
        HashMap map;
        ArrayList arrayList;
        zy0 zy0Var2 = zy0Var;
        float fE = gk2.e();
        q41 q41Var = new q41();
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        w52 w52Var = new w52();
        w41 w41Var = new w41();
        zy0Var.d();
        float fK = 0.0f;
        float fK2 = 0.0f;
        float fK3 = 0.0f;
        int iL = 0;
        int iL2 = 0;
        while (zy0Var.h()) {
            switch (zy0Var2.r(a)) {
                case 0:
                    iL = zy0Var.l();
                    continue;
                    zy0Var2 = zy0Var;
                case 1:
                    iL2 = zy0Var.l();
                    continue;
                    zy0Var2 = zy0Var;
                case 2:
                    fK = (float) zy0Var.k();
                    continue;
                    zy0Var2 = zy0Var;
                case 3:
                    map = map4;
                    arrayList = arrayList3;
                    fK2 = ((float) zy0Var.k()) - 0.01f;
                    break;
                case 4:
                    map = map4;
                    arrayList = arrayList3;
                    fK3 = (float) zy0Var.k();
                    break;
                case 5:
                    String[] strArrSplit = zy0Var.n().split("\\.");
                    if (!gk2.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        w41Var.a("Lottie only supports bodymovin >= 4.4.0");
                        continue;
                    }
                    zy0Var2 = zy0Var;
                case 6:
                    e(zy0Var2, w41Var, arrayList2, q41Var);
                    continue;
                    zy0Var2 = zy0Var;
                case 7:
                    b(zy0Var2, w41Var, map2, map3);
                    continue;
                    zy0Var2 = zy0Var;
                case 8:
                    d(zy0Var2, map4);
                    continue;
                    zy0Var2 = zy0Var;
                case 9:
                    c(zy0Var2, w41Var, w52Var);
                    continue;
                    zy0Var2 = zy0Var;
                case 10:
                    f(zy0Var2, arrayList3);
                    continue;
                    zy0Var2 = zy0Var;
                default:
                    zy0Var.s();
                    zy0Var.t();
                    continue;
                    zy0Var2 = zy0Var;
            }
            map4 = map;
            arrayList3 = arrayList;
            zy0Var2 = zy0Var;
        }
        w41Var.s(new Rect(0, 0, (int) (iL * fE), (int) (iL2 * fE)), fK, fK2, fK3, arrayList2, q41Var, map2, map3, w52Var, map4, arrayList3);
        return w41Var;
    }

    public static void b(zy0 zy0Var, w41 w41Var, Map map, Map map2) {
        zy0Var.b();
        while (zy0Var.h()) {
            ArrayList arrayList = new ArrayList();
            q41 q41Var = new q41();
            zy0Var.d();
            int iL = 0;
            int iL2 = 0;
            String strN = null;
            String strN2 = null;
            String strN3 = null;
            while (zy0Var.h()) {
                int iR = zy0Var.r(b);
                if (iR == 0) {
                    strN = zy0Var.n();
                } else if (iR == 1) {
                    zy0Var.b();
                    while (zy0Var.h()) {
                        v01 v01VarA = w01.a(zy0Var, w41Var);
                        q41Var.j(v01VarA.d(), v01VarA);
                        arrayList.add(v01VarA);
                    }
                    zy0Var.e();
                } else if (iR == 2) {
                    iL = zy0Var.l();
                } else if (iR == 3) {
                    iL2 = zy0Var.l();
                } else if (iR == 4) {
                    strN2 = zy0Var.n();
                } else if (iR != 5) {
                    zy0Var.s();
                    zy0Var.t();
                } else {
                    strN3 = zy0Var.n();
                }
            }
            zy0Var.f();
            if (strN2 != null) {
                a61 a61Var = new a61(iL, iL2, strN, strN2, strN3);
                map2.put(a61Var.d(), a61Var);
            } else {
                map.put(strN, arrayList);
            }
        }
        zy0Var.e();
    }

    public static void c(zy0 zy0Var, w41 w41Var, w52 w52Var) {
        zy0Var.b();
        while (zy0Var.h()) {
            xf0 xf0VarA = yf0.a(zy0Var, w41Var);
            w52Var.k(xf0VarA.hashCode(), xf0VarA);
        }
        zy0Var.e();
    }

    public static void d(zy0 zy0Var, Map map) {
        zy0Var.d();
        while (zy0Var.h()) {
            if (zy0Var.r(c) != 0) {
                zy0Var.s();
                zy0Var.t();
            } else {
                zy0Var.b();
                while (zy0Var.h()) {
                    uf0 uf0VarA = zf0.a(zy0Var);
                    map.put(uf0VarA.b(), uf0VarA);
                }
                zy0Var.e();
            }
        }
        zy0Var.f();
    }

    public static void e(zy0 zy0Var, w41 w41Var, List list, q41 q41Var) {
        zy0Var.b();
        int i = 0;
        while (zy0Var.h()) {
            v01 v01VarA = w01.a(zy0Var, w41Var);
            if (v01VarA.f() == v01.a.IMAGE) {
                i++;
            }
            list.add(v01VarA);
            q41Var.j(v01VarA.d(), v01VarA);
            if (i > 4) {
                z31.c("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        zy0Var.e();
    }

    public static void f(zy0 zy0Var, List list) {
        zy0Var.b();
        while (zy0Var.h()) {
            zy0Var.d();
            float fK = 0.0f;
            String strN = null;
            float fK2 = 0.0f;
            while (zy0Var.h()) {
                int iR = zy0Var.r(d);
                if (iR == 0) {
                    strN = zy0Var.n();
                } else if (iR == 1) {
                    fK = (float) zy0Var.k();
                } else if (iR != 2) {
                    zy0Var.s();
                    zy0Var.t();
                } else {
                    fK2 = (float) zy0Var.k();
                }
            }
            zy0Var.f();
            list.add(new s81(strN, fK, fK2));
        }
        zy0Var.e();
    }
}
