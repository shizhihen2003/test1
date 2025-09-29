package defpackage;

import android.os.RemoteException;
import defpackage.a;

/* loaded from: classes.dex */
public interface tr2 extends qm0 {
    rs2 a();

    xs2 c();

    void c(double d, double d2, yr2 yr2Var);

    @Override // defpackage.qm0
    /* synthetic */ void getMapScreenShot(a.i iVar);

    void postInvalidate();

    @Override // defpackage.qm0
    /* synthetic */ void removecache(a.c cVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnCameraChangeListener(a.d dVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnInfoWindowClickListener(a.e eVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMapClickListener(a.f fVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMapLongClickListener(a.h hVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMapTouchListener(a.j jVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMaploadedListener(a.g gVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMarkerClickListener(a.k kVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMarkerDragListener(a.l lVar) throws RemoteException;

    @Override // defpackage.qm0
    /* synthetic */ void setOnMyLocationChangeListener(a.m mVar) throws RemoteException;
}
