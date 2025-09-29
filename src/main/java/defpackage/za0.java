package defpackage;

import android.hardware.camera2.CaptureRequest;
import defpackage.am;
import defpackage.hk;
import defpackage.nh;
import defpackage.ti;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class za0 {
    public final ti a;
    public final ab0 b;
    public final Executor c;
    public boolean d = false;
    public nh.a e;
    public ti.c f;

    public za0(ti tiVar, sl slVar, Executor executor) {
        this.a = tiVar;
        this.b = new ab0(slVar, 0);
        this.c = executor;
    }

    public final void a() {
        nh.a aVar = this.e;
        if (aVar != null) {
            aVar.f(new am.a("Cancelled by another setExposureCompensationIndex()"));
            this.e = null;
        }
        ti.c cVar = this.f;
        if (cVar != null) {
            this.a.e0(cVar);
            this.f = null;
        }
    }

    public void b(boolean z) {
        if (z == this.d) {
            return;
        }
        this.d = z;
        if (z) {
            return;
        }
        this.b.b(0);
        a();
    }

    public void c(hk.a aVar) {
        aVar.d(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.b.a()));
    }
}
