package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import defpackage.lm;
import defpackage.yk;
import java.util.List;

/* loaded from: classes.dex */
public class jm extends im {
    public jm(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    public static jm e(CameraDevice cameraDevice, Handler handler) {
        return new jm(cameraDevice, new lm.a(handler));
    }

    @Override // dm.a
    public void a(j22 j22Var) throws CameraAccessException, mk {
        lm.c(this.a, j22Var);
        yk.c cVar = new yk.c(j22Var.a(), j22Var.e());
        List listC = j22Var.c();
        Handler handler = ((lm.a) rn1.g((lm.a) this.b)).a;
        ps0 ps0VarB = j22Var.b();
        try {
            if (ps0VarB != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) ps0VarB.a();
                rn1.g(inputConfiguration);
                this.a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, j22.h(listC), cVar, handler);
            } else if (j22Var.d() == 1) {
                this.a.createConstrainedHighSpeedCaptureSession(lm.d(listC), cVar, handler);
            } else {
                this.a.createCaptureSessionByOutputConfigurations(j22.h(listC), cVar, handler);
            }
        } catch (CameraAccessException e) {
            throw mk.e(e);
        }
    }
}
