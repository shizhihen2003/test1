package defpackage;

/* loaded from: classes2.dex */
public class h02 extends q implements hy {
    public final fx c;

    public h02(wx wxVar, fx fxVar) {
        super(wxVar, true, true);
        this.c = fxVar;
    }

    @Override // defpackage.oy0
    public final boolean Y() {
        return true;
    }

    @Override // defpackage.hy
    public final hy getCallerFrame() {
        fx fxVar = this.c;
        if (fxVar instanceof hy) {
            return (hy) fxVar;
        }
        return null;
    }

    @Override // defpackage.q
    public void x0(Object obj) {
        fx fxVar = this.c;
        fxVar.resumeWith(vu.a(obj, fxVar));
    }

    @Override // defpackage.oy0
    public void y(Object obj) {
        m40.c(tt0.b(this.c), vu.a(obj, this.c), null, 2, null);
    }
}
