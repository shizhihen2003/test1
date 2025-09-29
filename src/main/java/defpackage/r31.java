package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public class r31 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(r31.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public r31(boolean z) {
        this._cur = new s31(8, z);
    }

    public final boolean a(Object obj) {
        while (true) {
            s31 s31Var = (s31) this._cur;
            int iA = s31Var.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                a0.a(a, this, s31Var, s31Var.i());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            s31 s31Var = (s31) this._cur;
            if (s31Var.d()) {
                return;
            } else {
                a0.a(a, this, s31Var, s31Var.i());
            }
        }
    }

    public final int c() {
        return ((s31) this._cur).f();
    }

    public final Object d() {
        while (true) {
            s31 s31Var = (s31) this._cur;
            Object objJ = s31Var.j();
            if (objJ != s31.h) {
                return objJ;
            }
            a0.a(a, this, s31Var, s31Var.i());
        }
    }
}
