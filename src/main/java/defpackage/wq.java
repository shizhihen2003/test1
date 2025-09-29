package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public abstract class wq extends q implements vq {
    public final vq c;

    public wq(wx wxVar, vq vqVar, boolean z, boolean z2) {
        super(wxVar, z, z2);
        this.c = vqVar;
    }

    @Override // defpackage.oy0
    public void B(Throwable th) {
        CancellationException cancellationExceptionQ0 = oy0.q0(this, th, null, 1, null);
        this.c.b(cancellationExceptionQ0);
        z(cancellationExceptionQ0);
    }

    public final vq B0() {
        return this.c;
    }

    @Override // defpackage.oy0, defpackage.dy0
    public final void b(CancellationException cancellationException) {
        if (W()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new ey0(E(), null, this);
        }
        B(cancellationException);
    }

    @Override // defpackage.fv1
    public Object d(fx fxVar) {
        Object objD = this.c.d(fxVar);
        ut0.c();
        return objD;
    }

    @Override // defpackage.k12
    public Object g(Object obj, fx fxVar) {
        return this.c.g(obj, fxVar);
    }

    @Override // defpackage.k12
    public boolean l(Throwable th) {
        return this.c.l(th);
    }

    @Override // defpackage.k12
    public boolean s() {
        return this.c.s();
    }
}
