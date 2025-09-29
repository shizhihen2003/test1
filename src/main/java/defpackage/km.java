package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* loaded from: classes.dex */
public class km extends jm {
    public km(CameraDevice cameraDevice) {
        super((CameraDevice) rn1.g(cameraDevice), null);
    }

    @Override // defpackage.jm, dm.a
    public void a(j22 j22Var) throws CameraAccessException, mk {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) j22Var.j();
        rn1.g(sessionConfiguration);
        try {
            this.a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }
}
