package defpackage;

import android.location.Location;
import android.os.Handler;
import android.os.RemoteException;
import android.view.View;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.MarkerOptions;
import defpackage.a;

/* loaded from: classes.dex */
public interface qm0 {
    ds A(CircleOptions circleOptions);

    float B();

    void C(boolean z);

    float E();

    void F(boolean z);

    Location G();

    void b(int i);

    void clear();

    void d();

    void destroy();

    void e();

    q81 f(MarkerOptions markerOptions);

    float g();

    void getMapScreenShot(a.i iVar);

    View getView();

    void h(boolean z);

    void i(tn tnVar);

    void j(a.b bVar);

    void k(boolean z);

    boolean m();

    Handler o();

    void onResume();

    CameraPosition p();

    void r(boolean z);

    void removecache(a.c cVar) throws RemoteException;

    void s(Location location);

    void setOnCameraChangeListener(a.d dVar) throws RemoteException;

    void setOnInfoWindowClickListener(a.e eVar) throws RemoteException;

    void setOnMapClickListener(a.f fVar) throws RemoteException;

    void setOnMapLongClickListener(a.h hVar) throws RemoteException;

    void setOnMapTouchListener(a.j jVar) throws RemoteException;

    void setOnMaploadedListener(a.g gVar) throws RemoteException;

    void setOnMarkerClickListener(a.k kVar) throws RemoteException;

    void setOnMarkerDragListener(a.l lVar) throws RemoteException;

    void setOnMyLocationChangeListener(a.m mVar) throws RemoteException;

    void t(int i);

    void u(boolean z);

    void v(tn tnVar);

    boolean w(String str);

    gi2 y();
}
