package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import defpackage.ov;
import defpackage.rp;

/* loaded from: classes.dex */
public final class hk extends rp {
    public static final ov.a B = ov.a.a("camera2.captureRequest.templateType", Integer.TYPE);
    public static final ov.a C = ov.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final ov.a D = ov.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final ov.a E = ov.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final ov.a F = ov.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final ov.a G = ov.a.a("camera2.cameraEvent.callback", pm.class);
    public static final ov.a H = ov.a.a("camera2.captureRequest.tag", Object.class);
    public static final ov.a I = ov.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    public static final class a implements cb0 {
        public final nc1 a = nc1.P();

        public hk a() {
            return new hk(si1.N(this.a));
        }

        @Override // defpackage.cb0
        public mc1 b() {
            return this.a;
        }

        public a d(CaptureRequest.Key key, Object obj) {
            this.a.o(hk.L(key), obj);
            return this;
        }
    }

    public hk(ov ovVar) {
        super(ovVar);
    }

    public static ov.a L(CaptureRequest.Key key) {
        return ov.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public pm M(pm pmVar) {
        return (pm) n().c(G, pmVar);
    }

    public rp N() {
        return rp.a.e(n()).d();
    }

    public Object O(Object obj) {
        return n().c(H, obj);
    }

    public int P(int i) {
        return ((Integer) n().c(B, Integer.valueOf(i))).intValue();
    }

    public CameraDevice.StateCallback Q(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) n().c(D, stateCallback);
    }

    public String R(String str) {
        return (String) n().c(I, str);
    }

    public CameraCaptureSession.CaptureCallback S(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) n().c(F, captureCallback);
    }

    public CameraCaptureSession.StateCallback T(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) n().c(E, stateCallback);
    }

    public long U(long j) {
        return ((Long) n().c(C, Long.valueOf(j))).longValue();
    }
}
