package defpackage;

import android.os.RemoteException;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.LatLng;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q81 {
    public mn0 a;

    public q81(mn0 mn0Var) {
        this.a = mn0Var;
    }

    public final void a() {
        try {
            mn0 mn0Var = this.a;
            if (mn0Var != null) {
                mn0Var.destroy();
            }
        } catch (Exception e) {
            ut2.j(e, "Marker", "destroy");
        }
    }

    public final ArrayList b() {
        try {
            return this.a.v();
        } catch (RemoteException e) {
            ut2.j(e, "Marker", "getIcons");
            throw new hz1(e);
        }
    }

    public final LatLng c() {
        mn0 mn0Var = this.a;
        if (mn0Var == null) {
            return null;
        }
        return mn0Var.f();
    }

    public final String d() {
        mn0 mn0Var = this.a;
        if (mn0Var == null) {
            return null;
        }
        return mn0Var.u();
    }

    public final String e() {
        mn0 mn0Var = this.a;
        if (mn0Var == null) {
            return null;
        }
        return mn0Var.getTitle();
    }

    public final boolean equals(Object obj) {
        mn0 mn0Var;
        if ((obj instanceof q81) && (mn0Var = this.a) != null) {
            return mn0Var.g(((q81) obj).a);
        }
        return false;
    }

    public final boolean f() {
        mn0 mn0Var = this.a;
        if (mn0Var == null) {
            return false;
        }
        return mn0Var.isVisible();
    }

    public final void g() {
        try {
            mn0 mn0Var = this.a;
            if (mn0Var != null) {
                mn0Var.remove();
            }
        } catch (Exception e) {
            ut2.j(e, "Marker", "remove");
        }
    }

    public final void h(float f, float f2) {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.i(f, f2);
        }
    }

    public final int hashCode() {
        mn0 mn0Var = this.a;
        return mn0Var == null ? super.hashCode() : mn0Var.d();
    }

    public final void i(BitmapDescriptor bitmapDescriptor) {
        mn0 mn0Var = this.a;
        if (mn0Var == null || bitmapDescriptor == null) {
            return;
        }
        mn0Var.m(bitmapDescriptor);
    }

    public final void j(Object obj) {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.l(obj);
        }
    }

    public final void k(LatLng latLng) {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.w(latLng);
        }
    }

    public final void l(float f) {
        try {
            this.a.r(f);
        } catch (RemoteException e) {
            ut2.j(e, "Marker", "setRotateAngle");
            throw new hz1(e);
        }
    }

    public final void m(String str) {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.p(str);
        }
    }

    public final void n(String str) {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.j(str);
        }
    }

    public final void o(boolean z) {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.setVisible(z);
        }
    }

    public final void p() {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            mn0Var.h();
        }
    }
}
