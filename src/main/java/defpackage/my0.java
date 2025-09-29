package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class my0 {
    public static final void a(wx wxVar, CancellationException cancellationException) {
        dy0 dy0Var = (dy0) wxVar.get(dy0.o);
        if (dy0Var != null) {
            dy0Var.b(cancellationException);
        }
    }

    public static /* synthetic */ void b(wx wxVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        ly0.a(wxVar, cancellationException);
    }

    public static final void c(wx wxVar) {
        dy0 dy0Var = (dy0) wxVar.get(dy0.o);
        if (dy0Var != null) {
            ly0.d(dy0Var);
        }
    }

    public static final void d(dy0 dy0Var) {
        if (!dy0Var.a()) {
            throw dy0Var.h();
        }
    }
}
