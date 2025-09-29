package defpackage;

import android.location.Location;
import defpackage.n31;

/* loaded from: classes.dex */
public final class c33 implements n31.a {
    public tr2 a;
    public Location b;

    public c33(tr2 tr2Var) {
        this.a = tr2Var;
    }

    @Override // n31.a
    public final void onLocationChanged(Location location) {
        this.b = location;
        try {
            if (this.a.m()) {
                this.a.s(location);
            }
        } catch (Throwable th) {
            ut2.j(th, "AMapOnLocationChangedListener", "onLocationChanged");
        }
    }
}
