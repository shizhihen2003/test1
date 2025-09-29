package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import defpackage.n31;
import defpackage.os0;

/* loaded from: classes.dex */
public final class c23 implements n31, ms0 {
    public n31.a b;
    public vt2 c;
    public os0 d;
    public Context g;
    public Bundle a = null;
    public boolean e = false;
    public long f = 2000;

    public c23(Context context) {
        this.g = context;
    }

    @Override // defpackage.n31
    public final void a() {
        this.b = null;
        vt2 vt2Var = this.c;
        if (vt2Var != null) {
            vt2Var.f();
            this.c.g();
        }
        this.c = null;
    }

    @Override // defpackage.n31
    public final void activate(n31.a aVar) {
        this.b = aVar;
        if (this.c == null) {
            this.c = new vt2(this.g);
            this.d = new os0();
            this.c.b(this);
            this.d.m(this.f);
            this.d.o(this.e);
            this.d.n(os0.a.Hight_Accuracy);
            this.c.c(this.d);
            this.c.a();
        }
    }

    @Override // defpackage.ms0
    public final void b(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (this.b == null || inner_3dMap_location == null) {
                return;
            }
            Bundle extras = inner_3dMap_location.getExtras();
            this.a = extras;
            if (extras == null) {
                this.a = new Bundle();
            }
            this.a.putInt("errorCode", inner_3dMap_location.k());
            this.a.putString("errorInfo", inner_3dMap_location.l());
            this.a.putInt("locationType", inner_3dMap_location.o());
            this.a.putFloat("Accuracy", inner_3dMap_location.getAccuracy());
            this.a.putString("AdCode", inner_3dMap_location.c());
            this.a.putString("Address", inner_3dMap_location.d());
            this.a.putString("AoiName", inner_3dMap_location.e());
            this.a.putString("City", inner_3dMap_location.g());
            this.a.putString("CityCode", inner_3dMap_location.h());
            this.a.putString("Country", inner_3dMap_location.i());
            this.a.putString("District", inner_3dMap_location.j());
            this.a.putString("Street", inner_3dMap_location.r());
            this.a.putString("StreetNum", inner_3dMap_location.s());
            this.a.putString("PoiName", inner_3dMap_location.p());
            this.a.putString("Province", inner_3dMap_location.q());
            this.a.putFloat("Speed", inner_3dMap_location.getSpeed());
            this.a.putString("Floor", inner_3dMap_location.m());
            this.a.putFloat("Bearing", inner_3dMap_location.getBearing());
            this.a.putString("BuildingId", inner_3dMap_location.f());
            this.a.putDouble("Altitude", inner_3dMap_location.getAltitude());
            inner_3dMap_location.setExtras(this.a);
            this.b.onLocationChanged(inner_3dMap_location);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
