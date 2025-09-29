package defpackage;

import android.graphics.Point;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public final class ys2 implements zr2 {
    public String a = "ProjectionDelegateImp";
    public tr2 b;

    public ys2(tr2 tr2Var) {
        this.b = tr2Var;
    }

    @Override // defpackage.tn0
    public final Point a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        yr2 yr2Var = new yr2();
        this.b.c(latLng.a, latLng.b, yr2Var);
        return new Point(yr2Var.a, yr2Var.b);
    }
}
