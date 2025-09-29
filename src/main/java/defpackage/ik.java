package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.opencv.android.CameraGLSurfaceView;

/* loaded from: classes3.dex */
public class ik extends org.opencv.android.a {
    public final String I;
    public CameraDevice J;
    public CameraCaptureSession K;
    public CaptureRequest.Builder L;
    public String M;
    public Size N;
    public HandlerThread O;
    public Handler P;
    public Semaphore Q;
    public final CameraDevice.StateCallback R;

    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            cameraDevice.close();
            ik.this.J = null;
            ik.this.Q.release();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            cameraDevice.close();
            ik.this.J = null;
            ik.this.Q.release();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            ik.this.J = cameraDevice;
            ik.this.Q.release();
            ik.this.D();
        }
    }

    public class b extends CameraCaptureSession.StateCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            ik.this.Q.release();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            ik.this.K = cameraCaptureSession;
            try {
                ik.this.L.set(CaptureRequest.CONTROL_AF_MODE, 4);
                ik.this.L.set(CaptureRequest.CONTROL_AE_MODE, 2);
                ik.this.K.setRepeatingRequest(ik.this.L.build(), null, ik.this.P);
            } catch (CameraAccessException unused) {
            }
            ik.this.Q.release();
        }
    }

    public ik(CameraGLSurfaceView cameraGLSurfaceView) {
        super(cameraGLSurfaceView);
        this.I = "Camera2Renderer";
        this.N = new Size(-1, -1);
        this.Q = new Semaphore(1);
        this.R = new a();
    }

    public boolean C(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("cacPreviewSize: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        if (this.M == null) {
            return false;
        }
        try {
            float f = i / i2;
            int i3 = 0;
            int i4 = 0;
            for (Size size : ((StreamConfigurationMap) ((CameraManager) this.H.getContext().getSystemService("camera")).getCameraCharacteristics(this.M).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(SurfaceTexture.class)) {
                int width = size.getWidth();
                int height = size.getHeight();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("trying size: ");
                sb2.append(width);
                sb2.append("x");
                sb2.append(height);
                if (i >= width && i2 >= height && i3 <= width && i4 <= height && Math.abs(f - (width / height)) < 0.2d) {
                    i4 = height;
                    i3 = width;
                }
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("best size: ");
            sb3.append(i3);
            sb3.append("x");
            sb3.append(i4);
            if (i3 != 0 && i4 != 0 && (this.N.getWidth() != i3 || this.N.getHeight() != i4)) {
                this.N = new Size(i3, i4);
                return true;
            }
        } catch (CameraAccessException | IllegalArgumentException | SecurityException unused) {
        }
        return false;
    }

    public final void D() {
        int width = this.N.getWidth();
        int height = this.N.getHeight();
        StringBuilder sb = new StringBuilder();
        sb.append("createCameraPreviewSession(");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append(")");
        if (width < 0 || height < 0) {
            return;
        }
        try {
            this.Q.acquire();
            if (this.J == null) {
                this.Q.release();
                return;
            }
            if (this.K != null) {
                this.Q.release();
                return;
            }
            SurfaceTexture surfaceTexture = this.B;
            if (surfaceTexture == null) {
                this.Q.release();
                return;
            }
            surfaceTexture.setDefaultBufferSize(width, height);
            Surface surface = new Surface(this.B);
            CaptureRequest.Builder builderCreateCaptureRequest = this.J.createCaptureRequest(1);
            this.L = builderCreateCaptureRequest;
            builderCreateCaptureRequest.addTarget(surface);
            this.J.createCaptureSession(Arrays.asList(surface), new b(), this.P);
        } catch (CameraAccessException unused) {
        } catch (InterruptedException e) {
            throw new RuntimeException("Interrupted while createCameraPreviewSession", e);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void E() throws InterruptedException {
        F();
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.O = handlerThread;
        handlerThread.start();
        this.P = new Handler(this.O.getLooper());
    }

    public final void F() throws InterruptedException {
        HandlerThread handlerThread = this.O;
        if (handlerThread == null) {
            return;
        }
        handlerThread.quitSafely();
        try {
            this.O.join();
            this.O = null;
            this.P = null;
        } catch (InterruptedException unused) {
        }
    }

    @Override // org.opencv.android.a
    public void a() {
        try {
            try {
                this.Q.acquire();
                CameraCaptureSession cameraCaptureSession = this.K;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                    this.K = null;
                }
                CameraDevice cameraDevice = this.J;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    this.J = null;
                }
                this.Q.release();
            } catch (InterruptedException e) {
                throw new RuntimeException("Interrupted while trying to lock camera closing.", e);
            }
        } catch (Throwable th) {
            this.Q.release();
            throw th;
        }
    }

    @Override // org.opencv.android.a
    public void f() throws InterruptedException {
        E();
        super.f();
    }

    @Override // org.opencv.android.a
    public void g() throws InterruptedException {
        super.g();
        F();
    }

    @Override // org.opencv.android.a
    public void q(int i) throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) this.H.getContext().getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (cameraIdList.length == 0) {
                return;
            }
            if (i != -1) {
                for (String str : cameraIdList) {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    if ((i == 99 && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 1) || (i == 98 && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                        this.M = str;
                        break;
                    }
                }
            } else {
                this.M = cameraIdList[0];
            }
            if (this.M != null) {
                if (!this.Q.tryAcquire(2500L, TimeUnit.MILLISECONDS)) {
                    throw new RuntimeException("Time out waiting to lock camera opening.");
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Opening camera: ");
                sb.append(this.M);
                cameraManager.openCamera(this.M, this.R, this.P);
            }
        } catch (CameraAccessException | IllegalArgumentException | InterruptedException | SecurityException unused) {
        }
    }

    @Override // org.opencv.android.a
    public void s(int i, int i2) throws InterruptedException {
        StringBuilder sb = new StringBuilder();
        sb.append("setCameraPreviewSize(");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append(")");
        int i3 = this.y;
        if (i3 > 0 && i3 < i) {
            i = i3;
        }
        int i4 = this.z;
        if (i4 > 0 && i4 < i2) {
            i2 = i4;
        }
        try {
            this.Q.acquire();
            boolean zC = C(i, i2);
            this.u = this.N.getWidth();
            this.v = this.N.getHeight();
            if (!zC) {
                this.Q.release();
                return;
            }
            if (this.K != null) {
                this.K.close();
                this.K = null;
            }
            this.Q.release();
            D();
        } catch (InterruptedException e) {
            this.Q.release();
            throw new RuntimeException("Interrupted while setCameraPreviewSize.", e);
        }
    }
}
