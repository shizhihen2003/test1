package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes.dex */
public interface ja2 {

    public static abstract class a {
        public void n(ja2 ja2Var) {
        }

        public void o(ja2 ja2Var) {
        }

        public void p(ja2 ja2Var) {
        }

        public abstract void q(ja2 ja2Var);

        public abstract void r(ja2 ja2Var);

        public abstract void s(ja2 ja2Var);

        public abstract void t(ja2 ja2Var);

        public void u(ja2 ja2Var, Surface surface) {
        }
    }

    void a();

    a c();

    void close();

    int e(List list, CameraCaptureSession.CaptureCallback captureCallback);

    yk f();

    void g();

    CameraDevice h();

    int i(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    void k();

    ListenableFuture m();
}
