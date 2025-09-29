package defpackage;

import android.os.RemoteException;

/* loaded from: classes.dex */
public final class gi2 {
    public final ao0 a;

    public gi2(ao0 ao0Var) {
        this.a = ao0Var;
    }

    public final void a(boolean z) {
        try {
            this.a.c(z);
        } catch (RemoteException e) {
            ut2.j(e, "UiSettings", "setCompassEnabled");
            e.printStackTrace();
        }
    }

    public final void b(int i) {
        try {
            this.a.b(i);
        } catch (RemoteException e) {
            ut2.j(e, "UiSettings", "setLogoPosition");
            e.printStackTrace();
        }
    }

    public final void c(boolean z) {
        try {
            this.a.h(z);
        } catch (RemoteException e) {
            ut2.j(e, "UiSettings", "setScaleControlsEnabled");
            e.printStackTrace();
        }
    }

    public final void d(boolean z) {
        try {
            this.a.k(z);
        } catch (RemoteException e) {
            ut2.j(e, "UiSettings", "setScrollGesturesEnabled");
            e.printStackTrace();
        }
    }

    public final void e(boolean z) {
        try {
            this.a.i(z);
        } catch (RemoteException e) {
            ut2.j(e, "UiSettings", "setZoomControlsEnabled");
            e.printStackTrace();
        }
    }

    public final void f(boolean z) {
        try {
            this.a.g(z);
        } catch (RemoteException e) {
            ut2.j(e, "UiSettings", "setZoomGesturesEnabled");
            e.printStackTrace();
        }
    }
}
