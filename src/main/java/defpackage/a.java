package defpackage;

import android.os.RemoteException;
import android.view.View;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;

/* loaded from: classes.dex */
public final class a {
    public final qm0 a;
    public gi2 b;

    /* renamed from: a$a, reason: collision with other inner class name */
    public interface InterfaceC0000a {
    }

    public interface b {
        View k(q81 q81Var);

        View m(q81 q81Var);
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
    }

    public interface f {
        void a(LatLng latLng);
    }

    public interface g {
    }

    public interface h {
    }

    public interface i {
    }

    public interface j {
    }

    public interface k {
        boolean j(q81 q81Var);
    }

    public interface l {
    }

    public interface m {
    }

    public a(qm0 qm0Var) {
        this.a = qm0Var;
    }

    public final qm0 a() {
        return this.a;
    }

    public final q81 b(MarkerOptions markerOptions) {
        try {
            return a().f(markerOptions);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "addMarker");
            return null;
        }
    }

    public final void c() {
        try {
            if (a() != null) {
                a().clear();
            }
        } catch (RemoteException e2) {
            ut2.j(e2, "AMap", "clear");
            throw new hz1(e2);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "clear");
        }
    }

    public final gi2 d() {
        try {
            if (this.b == null) {
                this.b = a().y();
            }
            return this.b;
        } catch (Throwable th) {
            ut2.j(th, "AMap", "getUiSettings");
            return null;
        }
    }

    public final void e() {
        g();
    }

    public final void f(tn tnVar) {
        try {
            a().i(tnVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "moveCamera");
        }
    }

    public final void g() {
        a().e();
    }

    public final void getMapScreenShot(i iVar) {
        a().getMapScreenShot(iVar);
        e();
    }

    public final void h(b bVar) {
        try {
            a().j(bVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setInfoWindowAdapter");
        }
    }

    public final void removecache(c cVar) {
        try {
            this.a.removecache(cVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "removecache");
        }
    }

    public final void setOnCameraChangeListener(d dVar) {
        try {
            a().setOnCameraChangeListener(dVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnCameraChangeListener");
        }
    }

    public final void setOnInfoWindowClickListener(e eVar) {
        try {
            a().setOnInfoWindowClickListener(eVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnInfoWindowClickListener");
        }
    }

    public final void setOnMapClickListener(f fVar) {
        try {
            a().setOnMapClickListener(fVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMapClickListener");
        }
    }

    public final void setOnMapLoadedListener(g gVar) {
        try {
            a().setOnMaploadedListener(gVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMapLoadedListener");
        }
    }

    public final void setOnMapLongClickListener(h hVar) {
        try {
            a().setOnMapLongClickListener(hVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMapLongClickListener");
        }
    }

    public final void setOnMapTouchListener(j jVar) {
        try {
            this.a.setOnMapTouchListener(jVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMapTouchListener");
        }
    }

    public final void setOnMarkerClickListener(k kVar) {
        try {
            a().setOnMarkerClickListener(kVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMarkerClickListener");
        }
    }

    public final void setOnMarkerDragListener(l lVar) {
        try {
            a().setOnMarkerDragListener(lVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMarkerDragListener");
        }
    }

    public final void setOnMyLocationChangeListener(m mVar) {
        try {
            a().setOnMyLocationChangeListener(mVar);
        } catch (Throwable th) {
            ut2.j(th, "AMap", "setOnMyLocaitonChangeListener");
        }
    }
}
