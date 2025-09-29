package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import defpackage.hk;

/* loaded from: classes.dex */
public class e3 {
    public final Range a;

    public e3(rr1 rr1Var) {
        f3 f3Var = (f3) rr1Var.b(f3.class);
        if (f3Var == null) {
            this.a = null;
        } else {
            this.a = f3Var.b();
        }
    }

    public void a(hk.a aVar) {
        Range range = this.a;
        if (range != null) {
            aVar.d(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
    }
}
