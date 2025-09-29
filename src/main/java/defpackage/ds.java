package defpackage;

import android.os.RemoteException;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public final class ds {
    public final wm0 a;

    public ds(wm0 wm0Var) {
        this.a = wm0Var;
    }

    public final int a() {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return 0;
            }
            return wm0Var.f();
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "getFillColor");
            throw new hz1(e);
        }
    }

    public final String b() {
        try {
            wm0 wm0Var = this.a;
            return wm0Var == null ? "" : wm0Var.getId();
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "getId");
            throw new hz1(e);
        }
    }

    public final int c() {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return 0;
            }
            return wm0Var.b();
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "getStrokeColor");
            throw new hz1(e);
        }
    }

    public final float d() {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return 0.0f;
            }
            return wm0Var.m();
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "getStrokeWidth");
            throw new hz1(e);
        }
    }

    public final boolean e() {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return false;
            }
            return wm0Var.isVisible();
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "isVisible");
            throw new hz1(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ds)) {
            return false;
        }
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return false;
            }
            return wm0Var.h(((ds) obj).a);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "equals");
            throw new hz1(e);
        }
    }

    public final void f(LatLng latLng) {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return;
            }
            wm0Var.i(latLng);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "setCenter");
            throw new hz1(e);
        }
    }

    public final void g(int i) {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return;
            }
            wm0Var.k(i);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "setFillColor");
            throw new hz1(e);
        }
    }

    public final void h(double d) {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return;
            }
            wm0Var.j(d);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "setRadius");
            throw new hz1(e);
        }
    }

    public final int hashCode() {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return 0;
            }
            return wm0Var.d();
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "hashCode");
            throw new hz1(e);
        }
    }

    public final void i(int i) {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return;
            }
            wm0Var.g(i);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "setStrokeColor");
            throw new hz1(e);
        }
    }

    public final void j(float f) {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return;
            }
            wm0Var.l(f);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "setStrokeWidth");
            throw new hz1(e);
        }
    }

    public final void k(boolean z) {
        try {
            wm0 wm0Var = this.a;
            if (wm0Var == null) {
                return;
            }
            wm0Var.setVisible(z);
        } catch (RemoteException e) {
            ut2.j(e, "Circle", "setVisible");
            throw new hz1(e);
        }
    }
}
