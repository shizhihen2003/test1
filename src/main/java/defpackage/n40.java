package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public final class n40 extends h02 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(n40.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public n40(wx wxVar, fx fxVar) {
        super(wxVar, fxVar);
        this._decision = 0;
    }

    private final boolean C0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!d.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean D0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!d.compareAndSet(this, 0, 1));
        return true;
    }

    public final Object B0() {
        if (D0()) {
            return ut0.c();
        }
        Object objH = py0.h(R());
        if (objH instanceof ru) {
            throw ((ru) objH).a;
        }
        return objH;
    }

    @Override // defpackage.h02, defpackage.q
    public void x0(Object obj) {
        if (C0()) {
            return;
        }
        m40.c(tt0.b(this.c), vu.a(obj, this.c), null, 2, null);
    }

    @Override // defpackage.h02, defpackage.oy0
    public void y(Object obj) {
        x0(obj);
    }
}
