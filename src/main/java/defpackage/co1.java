package defpackage;

import android.hardware.camera2.CaptureRequest;
import defpackage.hk;
import defpackage.i22;

/* loaded from: classes.dex */
public abstract class co1 {
    public static void a(i22.b bVar) {
        if (((do1) q30.a(do1.class)) == null) {
            return;
        }
        hk.a aVar = new hk.a();
        aVar.d(CaptureRequest.TONEMAP_MODE, 2);
        bVar.g(aVar.a());
    }
}
