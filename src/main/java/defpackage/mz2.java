package defpackage;

import android.graphics.Point;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import defpackage.d81;

/* loaded from: classes.dex */
public final class mz2 {
    public m03 a;
    public int b;

    public mz2(m03 m03Var) {
        this.a = m03Var;
    }

    public final void a(d81 d81Var) {
        try {
            m03 m03Var = this.a;
            if (m03Var != null && m03Var.u0() != null) {
                float fB = this.a.B();
                d81.a aVar = d81Var.a;
                if (aVar == d81.a.scrollBy) {
                    hs2 hs2Var = this.a.c;
                    if (hs2Var != null) {
                        hs2Var.u((int) d81Var.b, (int) d81Var.c);
                    }
                    this.a.postInvalidate();
                } else if (aVar == d81.a.zoomIn) {
                    this.a.u0().l(true);
                } else if (aVar == d81.a.zoomOut) {
                    this.a.u0().l(false);
                } else if (aVar == d81.a.zoomTo) {
                    this.a.u0().b(d81Var.d);
                } else if (aVar == d81.a.zoomBy) {
                    float fN = this.a.N(d81Var.e + fB);
                    Point point = d81Var.h;
                    float f = fN - fB;
                    if (point != null) {
                        this.a.S(f, point, false, 0L);
                    } else {
                        this.a.u0().b(fN);
                    }
                } else if (aVar == d81.a.newCameraPosition) {
                    CameraPosition cameraPosition = d81Var.f;
                    if (cameraPosition != null) {
                        LatLng latLng = cameraPosition.a;
                        this.a.u0().j(new sr2((int) (latLng.a * 1000000.0d), (int) (latLng.b * 1000000.0d)), cameraPosition.b);
                    }
                } else if (aVar == d81.a.changeCenter) {
                    LatLng latLng2 = d81Var.f.a;
                    this.a.u0().i(new sr2((int) (latLng2.a * 1000000.0d), (int) (latLng2.b * 1000000.0d)));
                } else if (aVar == d81.a.newLatLngBounds || aVar == d81.a.newLatLngBoundsWithSize) {
                    this.a.V(d81Var, false, -1L);
                } else {
                    d81Var.g = true;
                }
                if (fB != this.b && this.a.e0().d()) {
                    this.a.K0();
                }
                u33.a().c();
            }
        } catch (Exception e) {
            ut2.j(e, "AMapCallback", "runCameraUpdate");
        }
    }
}
