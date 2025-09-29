package defpackage;

import defpackage.my1;
import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public abstract class o40 extends yb2 {
    public int c;

    public o40(int i) {
        this.c = i;
    }

    public abstract void a(Object obj, Throwable th);

    public abstract fx b();

    public Throwable d(Object obj) {
        ru ruVar = obj instanceof ru ? (ru) obj : null;
        if (ruVar != null) {
            return ruVar.a;
        }
        return null;
    }

    public Object e(Object obj) {
        return obj;
    }

    public final void f(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            ea0.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        rt0.c(th);
        cy.a(b().getContext(), new jy("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        cc2 cc2Var = this.b;
        try {
            l40 l40Var = (l40) b();
            fx fxVar = l40Var.e;
            Object obj = l40Var.g;
            wx context = fxVar.getContext();
            Object objC = ud2.c(context, obj);
            li2 li2VarG = objC != ud2.a ? xx.g(fxVar, context, objC) : null;
            try {
                wx context2 = fxVar.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                dy0 dy0Var = (thD == null && p40.b(this.c)) ? (dy0) context2.get(dy0.o) : null;
                if (dy0Var != null && !dy0Var.a()) {
                    CancellationException cancellationExceptionH = dy0Var.h();
                    a(objG, cancellationExceptionH);
                    my1.a aVar = my1.a;
                    fxVar.resumeWith(my1.a(oy1.a(cancellationExceptionH)));
                } else if (thD != null) {
                    my1.a aVar2 = my1.a;
                    fxVar.resumeWith(my1.a(oy1.a(thD)));
                } else {
                    my1.a aVar3 = my1.a;
                    fxVar.resumeWith(my1.a(e(objG)));
                }
                pi2 pi2Var = pi2.a;
                if (li2VarG == null || li2VarG.B0()) {
                    ud2.a(context, objC);
                }
                try {
                    cc2Var.a();
                    objA2 = my1.a(pi2.a);
                } catch (Throwable th) {
                    my1.a aVar4 = my1.a;
                    objA2 = my1.a(oy1.a(th));
                }
                f(null, my1.b(objA2));
            } catch (Throwable th2) {
                if (li2VarG == null || li2VarG.B0()) {
                    ud2.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                my1.a aVar5 = my1.a;
                cc2Var.a();
                objA = my1.a(pi2.a);
            } catch (Throwable th4) {
                my1.a aVar6 = my1.a;
                objA = my1.a(oy1.a(th4));
            }
            f(th3, my1.b(objA));
        }
    }
}
