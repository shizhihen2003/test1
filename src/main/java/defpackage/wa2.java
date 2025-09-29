package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import defpackage.ja2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class wa2 extends ja2.a {
    public final List a;

    public static class a extends ja2.a {
        public final CameraCaptureSession.StateCallback a;

        public a(CameraCaptureSession.StateCallback stateCallback) {
            this.a = stateCallback;
        }

        @Override // ja2.a
        public void n(ja2 ja2Var) {
            this.a.onActive(ja2Var.f().c());
        }

        @Override // ja2.a
        public void o(ja2 ja2Var) {
            h6.b(this.a, ja2Var.f().c());
        }

        @Override // ja2.a
        public void p(ja2 ja2Var) {
            this.a.onClosed(ja2Var.f().c());
        }

        @Override // ja2.a
        public void q(ja2 ja2Var) {
            this.a.onConfigureFailed(ja2Var.f().c());
        }

        @Override // ja2.a
        public void r(ja2 ja2Var) {
            this.a.onConfigured(ja2Var.f().c());
        }

        @Override // ja2.a
        public void s(ja2 ja2Var) {
            this.a.onReady(ja2Var.f().c());
        }

        @Override // ja2.a
        public void t(ja2 ja2Var) {
        }

        @Override // ja2.a
        public void u(ja2 ja2Var, Surface surface) {
            d6.a(this.a, ja2Var.f().c(), surface);
        }

        public a(List list) {
            this(pl.a(list));
        }
    }

    public wa2(List list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(list);
    }

    public static ja2.a v(ja2.a... aVarArr) {
        return new wa2(Arrays.asList(aVarArr));
    }

    @Override // ja2.a
    public void n(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).n(ja2Var);
        }
    }

    @Override // ja2.a
    public void o(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).o(ja2Var);
        }
    }

    @Override // ja2.a
    public void p(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).p(ja2Var);
        }
    }

    @Override // ja2.a
    public void q(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).q(ja2Var);
        }
    }

    @Override // ja2.a
    public void r(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).r(ja2Var);
        }
    }

    @Override // ja2.a
    public void s(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).s(ja2Var);
        }
    }

    @Override // ja2.a
    public void t(ja2 ja2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).t(ja2Var);
        }
    }

    @Override // ja2.a
    public void u(ja2 ja2Var, Surface surface) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ja2.a) it.next()).u(ja2Var, surface);
        }
    }
}
