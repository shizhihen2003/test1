package defpackage;

import defpackage.my1;

/* loaded from: classes2.dex */
public abstract class p40 {
    public static final void a(o40 o40Var, int i) {
        fx fxVarB = o40Var.b();
        boolean z = i == 4;
        if (z || !(fxVarB instanceof l40) || b(i) != b(o40Var.c)) {
            d(o40Var, fxVarB, z);
            return;
        }
        yx yxVar = ((l40) fxVarB).d;
        wx context = fxVarB.getContext();
        if (yxVar.isDispatchNeeded(context)) {
            yxVar.dispatch(context, o40Var);
        } else {
            e(o40Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final void d(o40 o40Var, fx fxVar, boolean z) {
        Object objE;
        Object objG = o40Var.g();
        Throwable thD = o40Var.d(objG);
        if (thD != null) {
            my1.a aVar = my1.a;
            objE = oy1.a(thD);
        } else {
            my1.a aVar2 = my1.a;
            objE = o40Var.e(objG);
        }
        Object objA = my1.a(objE);
        if (!z) {
            fxVar.resumeWith(objA);
            return;
        }
        l40 l40Var = (l40) fxVar;
        fx fxVar2 = l40Var.e;
        Object obj = l40Var.g;
        wx context = fxVar2.getContext();
        Object objC = ud2.c(context, obj);
        li2 li2VarG = objC != ud2.a ? xx.g(fxVar2, context, objC) : null;
        try {
            l40Var.e.resumeWith(objA);
            pi2 pi2Var = pi2.a;
        } finally {
            if (li2VarG == null || li2VarG.B0()) {
                ud2.a(context, objC);
            }
        }
    }

    public static final void e(o40 o40Var) {
        u90 u90VarB = vd2.a.b();
        if (u90VarB.u()) {
            u90VarB.l(o40Var);
            return;
        }
        u90VarB.s(true);
        try {
            d(o40Var, o40Var.b(), true);
            do {
            } while (u90VarB.z());
        } finally {
            try {
            } finally {
            }
        }
    }
}
