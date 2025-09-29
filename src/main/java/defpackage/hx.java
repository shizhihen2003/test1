package defpackage;

import defpackage.wx;

/* loaded from: classes2.dex */
public abstract class hx extends fc {
    private final wx _context;
    private transient fx intercepted;

    public hx(fx fxVar, wx wxVar) {
        super(fxVar);
        this._context = wxVar;
    }

    @Override // defpackage.fx
    public wx getContext() {
        wx wxVar = this._context;
        rt0.c(wxVar);
        return wxVar;
    }

    public final fx intercepted() {
        fx fxVarInterceptContinuation = this.intercepted;
        if (fxVarInterceptContinuation == null) {
            ix ixVar = (ix) getContext().get(ix.k);
            if (ixVar == null || (fxVarInterceptContinuation = ixVar.interceptContinuation(this)) == null) {
                fxVarInterceptContinuation = this;
            }
            this.intercepted = fxVarInterceptContinuation;
        }
        return fxVarInterceptContinuation;
    }

    @Override // defpackage.fc
    public void releaseIntercepted() {
        fx fxVar = this.intercepted;
        if (fxVar != null && fxVar != this) {
            wx.b bVar = getContext().get(ix.k);
            rt0.c(bVar);
            ((ix) bVar).releaseInterceptedContinuation(fxVar);
        }
        this.intercepted = qu.a;
    }

    public hx(fx fxVar) {
        this(fxVar, fxVar != null ? fxVar.getContext() : null);
    }
}
