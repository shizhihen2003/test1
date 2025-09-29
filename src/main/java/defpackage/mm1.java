package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.services.core.PoiItemV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class mm1 {
    public final List a;
    public final a b;
    public final ArrayList c = new ArrayList();

    public mm1(a aVar, ArrayList arrayList) {
        this.b = aVar;
        this.a = arrayList;
    }

    public final void a() {
        try {
            List list = this.a;
            rt0.c(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                a aVar = this.b;
                rt0.c(aVar);
                q81 q81VarB = aVar.b(d(i));
                rt0.e(q81VarB, n72.a("yl6SBEVTyVDZEthnCgg=\n", "qzr2SSQhojU=\n"));
                q81VarB.j(Integer.valueOf(i));
                this.c.add(q81VarB);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final BitmapDescriptor b(int i) {
        return null;
    }

    public final LatLngBounds c() {
        LatLngBounds.a aVarE = LatLngBounds.e();
        rt0.e(aVarE, n72.a("UOC8pWWjaiwcu/vg\n", "MpXVyQHGGAQ=\n"));
        List list = this.a;
        rt0.c(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            aVarE.c(new LatLng(((PoiItemV2) this.a.get(i)).b().b(), ((PoiItemV2) this.a.get(i)).b().c()));
        }
        LatLngBounds latLngBoundsB = aVarE.b();
        rt0.e(latLngBoundsB, n72.a("9PbyNPkVbX+4qg==\n", "loObWJ09Q1E=\n"));
        return latLngBoundsB;
    }

    public final MarkerOptions d(int i) {
        MarkerOptions markerOptions = new MarkerOptions();
        List list = this.a;
        rt0.c(list);
        MarkerOptions markerOptionsN = markerOptions.s(new LatLng(((PoiItemV2) list.get(i)).b().b(), ((PoiItemV2) this.a.get(i)).b().c())).v(f(i)).u(e(i)).n(b(i));
        rt0.e(markerOptionsN, n72.a("a0wNhT3WCaEr\n", "Ai9i6xX4J48=\n"));
        return markerOptionsN;
    }

    public final String e(int i) {
        List list = this.a;
        rt0.c(list);
        String strC = ((PoiItemV2) list.get(i)).c();
        rt0.e(strC, n72.a("9d6vRg3lvjD3z/M7TaLn\n", "krvbFWOMzkA=\n"));
        return strC;
    }

    public final String f(int i) {
        List list = this.a;
        rt0.c(list);
        String strD = ((PoiItemV2) list.get(i)).d();
        rt0.e(strD, n72.a("4V4hylBSFJiuFXuwEA==\n", "hjtVnjkmeP0=\n"));
        return strD;
    }

    public final void g() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((q81) it.next()).g();
        }
    }

    public final void h() {
        try {
            List list = this.a;
            if (list != null && list.size() > 0) {
                if (this.b == null) {
                    return;
                }
                if (this.a.size() == 1) {
                    this.b.f(un.d(new LatLng(((PoiItemV2) this.a.get(0)).b().b(), ((PoiItemV2) this.a.get(0)).b().c()), 18.0f));
                } else {
                    this.b.f(un.c(c(), 30));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
