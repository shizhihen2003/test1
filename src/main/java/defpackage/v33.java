package defpackage;

import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import defpackage.d81;

/* loaded from: classes.dex */
public final class v33 extends d81 {
    public float p;
    public float q;
    public yr2 r;

    public static v33 a() {
        return new v33();
    }

    public static v33 b(yr2 yr2Var, float f, float f2, float f3) {
        v33 v33VarA = a();
        v33VarA.a = d81.a.changeGeoCenterZoomTiltBearing;
        v33VarA.r = yr2Var;
        v33VarA.d = f;
        v33VarA.q = f2;
        v33VarA.p = f3;
        return v33VarA;
    }

    public static v33 c(CameraPosition cameraPosition) {
        v33 v33VarA = a();
        v33VarA.a = d81.a.newCameraPosition;
        v33VarA.f = cameraPosition;
        return v33VarA;
    }

    public static v33 d(LatLng latLng) {
        v33 v33VarA = a();
        v33VarA.a = d81.a.changeCenter;
        v33VarA.f = new CameraPosition(latLng, 0.0f, 0.0f, 0.0f);
        return v33VarA;
    }

    public static v33 e(LatLng latLng, float f) {
        return c(CameraPosition.b().c(latLng).e(f).b());
    }

    public static v33 f(LatLng latLng, float f, float f2, float f3) {
        return c(CameraPosition.b().c(latLng).e(f).a(f2).d(f3).b());
    }

    public static v33 g(LatLngBounds latLngBounds, int i) {
        v33 v33VarA = a();
        v33VarA.a = d81.a.newLatLngBounds;
        v33VarA.i = latLngBounds;
        v33VarA.j = i;
        v33VarA.k = i;
        v33VarA.l = i;
        v33VarA.m = i;
        return v33VarA;
    }

    public static v33 h() {
        v33 v33VarA = a();
        v33VarA.a = d81.a.zoomIn;
        return v33VarA;
    }

    public static v33 i() {
        v33 v33VarA = a();
        v33VarA.a = d81.a.zoomOut;
        return v33VarA;
    }
}
