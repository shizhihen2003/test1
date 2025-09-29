package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import defpackage.yk;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class ol implements yk.a {
    public final CameraCaptureSession a;
    public final Object b;

    public static class a {
        public final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }
    }

    public ol(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.a = (CameraCaptureSession) rn1.g(cameraCaptureSession);
        this.b = obj;
    }

    public static yk.a d(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new ol(cameraCaptureSession, new a(handler));
    }

    @Override // yk.a
    public int a(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.a.setRepeatingRequest(captureRequest, new yk.b(executor, captureCallback), ((a) this.b).a);
    }

    @Override // yk.a
    public CameraCaptureSession b() {
        return this.a;
    }

    @Override // yk.a
    public int c(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.a.captureBurst(list, new yk.b(executor, captureCallback), ((a) this.b).a);
    }
}
