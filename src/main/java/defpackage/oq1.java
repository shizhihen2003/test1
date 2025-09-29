package defpackage;

import android.graphics.Point;
import android.os.RemoteException;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public class oq1 {
    public final tn0 a;

    public oq1(tn0 tn0Var) {
        this.a = tn0Var;
    }

    public Point a(LatLng latLng) {
        try {
            return this.a.a(latLng);
        } catch (RemoteException e) {
            ut2.j(e, "Projection", "toScreenLocation");
            throw new hz1(e);
        }
    }
}
