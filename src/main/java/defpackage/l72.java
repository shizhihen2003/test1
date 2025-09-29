package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class l72 implements zf1, vf1 {
    public static l72 a = new l72();

    public static Object e(r00 r00Var) {
        qu0 qu0VarO = r00Var.o();
        if (qu0VarO.A() == 4) {
            String strT = qu0VarO.t();
            qu0VarO.o(16);
            return strT;
        }
        if (qu0VarO.A() == 2) {
            String strR = qu0VarO.R();
            qu0VarO.o(16);
            return strR;
        }
        Object objU = r00Var.u();
        if (objU == null) {
            return null;
        }
        return objU.toString();
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        f(ev0Var, (String) obj);
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        if (type == StringBuffer.class) {
            qu0 qu0Var = r00Var.f;
            if (qu0Var.A() == 4) {
                String strT = qu0Var.t();
                qu0Var.o(16);
                return new StringBuffer(strT);
            }
            Object objU = r00Var.u();
            if (objU == null) {
                return null;
            }
            return new StringBuffer(objU.toString());
        }
        if (type != StringBuilder.class) {
            return e(r00Var);
        }
        qu0 qu0Var2 = r00Var.f;
        if (qu0Var2.A() == 4) {
            String strT2 = qu0Var2.t();
            qu0Var2.o(16);
            return new StringBuilder(strT2);
        }
        Object objU2 = r00Var.u();
        if (objU2 == null) {
            return null;
        }
        return new StringBuilder(objU2.toString());
    }

    @Override // defpackage.vf1
    public int c() {
        return 4;
    }

    public void f(ev0 ev0Var, String str) {
        c22 c22Var = ev0Var.k;
        if (str == null) {
            c22Var.F(d22.WriteNullStringAsEmpty);
        } else {
            c22Var.G(str);
        }
    }
}
