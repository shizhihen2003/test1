package defpackage;

import android.hardware.camera2.CaptureRequest;
import defpackage.hk;

/* loaded from: classes.dex */
public class rp0 {
    public void a(int i, hk.a aVar) {
        if (((sp0) q30.a(sp0.class)) == null) {
            return;
        }
        if (i == 0) {
            aVar.d(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i != 1) {
                return;
            }
            aVar.d(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
