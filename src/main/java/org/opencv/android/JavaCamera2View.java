package org.opencv.android;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Size;
import android.view.Surface;
import defpackage.ez;
import defpackage.u42;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.opencv.android.CameraBridgeViewBase;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;

@TargetApi(21)
/* loaded from: classes3.dex */
public class JavaCamera2View extends CameraBridgeViewBase {
    public HandlerThread A;
    public Handler B;
    public final CameraDevice.StateCallback C;
    public ImageReader t;
    public int u;
    public CameraDevice v;
    public CameraCaptureSession w;
    public CaptureRequest.Builder x;
    public String y;
    public Size z;

    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            cameraDevice.close();
            JavaCamera2View.this.v = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            cameraDevice.close();
            JavaCamera2View.this.v = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) throws CameraAccessException {
            JavaCamera2View javaCamera2View = JavaCamera2View.this;
            javaCamera2View.v = cameraDevice;
            javaCamera2View.q();
        }
    }

    public class b implements ImageReader.OnImageAvailableListener {
        public b() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            if (imageAcquireLatestImage == null) {
                return;
            }
            imageAcquireLatestImage.getPlanes();
            d dVar = JavaCamera2View.this.new d(imageAcquireLatestImage);
            JavaCamera2View.this.e(dVar);
            dVar.c();
            imageAcquireLatestImage.close();
        }
    }

    public class c extends CameraCaptureSession.StateCallback {
        public c() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            JavaCamera2View javaCamera2View = JavaCamera2View.this;
            if (javaCamera2View.v == null) {
                return;
            }
            javaCamera2View.w = cameraCaptureSession;
            try {
                javaCamera2View.x.set(CaptureRequest.CONTROL_AF_MODE, 4);
                JavaCamera2View.this.x.set(CaptureRequest.CONTROL_AE_MODE, 2);
                JavaCamera2View javaCamera2View2 = JavaCamera2View.this;
                javaCamera2View2.w.setRepeatingRequest(javaCamera2View2.x.build(), null, JavaCamera2View.this.B);
            } catch (Exception unused) {
            }
        }
    }

    public class d implements CameraBridgeViewBase.b {
        public Image a;
        public Mat b = new Mat();
        public Mat c = new Mat();

        public d(Image image) {
            this.a = image;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.b
        public Mat a() {
            Image.Plane[] planes = this.a.getPlanes();
            Mat mat = new Mat(this.a.getHeight(), this.a.getWidth(), ez.a, planes[0].getBuffer(), planes[0].getRowStride());
            this.c = mat;
            return mat;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.b
        public Mat b() {
            int i;
            Image.Plane[] planes = this.a.getPlanes();
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            if (planes[1].getPixelStride() == 2) {
                ByteBuffer buffer = planes[0].getBuffer();
                int rowStride = planes[0].getRowStride();
                ByteBuffer buffer2 = planes[1].getBuffer();
                int rowStride2 = planes[1].getRowStride();
                ByteBuffer buffer3 = planes[2].getBuffer();
                int rowStride3 = planes[2].getRowStride();
                Mat mat = new Mat(height, width, ez.a, buffer, rowStride);
                int i2 = height / 2;
                int i3 = width / 2;
                int i4 = ez.b;
                Mat mat2 = new Mat(i2, i3, i4, buffer2, rowStride2);
                Mat mat3 = new Mat(i2, i3, i4, buffer3, rowStride3);
                if (mat3.c() - mat2.c() > 0) {
                    Imgproc.c(mat, mat2, this.b, 94);
                } else {
                    Imgproc.c(mat, mat3, this.b, 96);
                }
                return this.b;
            }
            int i5 = height / 2;
            int i6 = height + i5;
            byte[] bArr = new byte[width * i6];
            ByteBuffer buffer4 = planes[0].getBuffer();
            ByteBuffer buffer5 = planes[1].getBuffer();
            ByteBuffer buffer6 = planes[2].getBuffer();
            int rowStride4 = planes[0].getRowStride();
            if (rowStride4 == width) {
                i = width * height;
                buffer4.get(bArr, 0, i);
            } else {
                int i7 = rowStride4 - width;
                int i8 = 0;
                for (int i9 = 0; i9 < height; i9++) {
                    buffer4.get(bArr, i8, width);
                    i8 += width;
                    if (i9 < height - 1) {
                        buffer4.position(buffer4.position() + i7);
                    }
                }
                i = i8;
            }
            int i10 = width / 2;
            int rowStride5 = planes[1].getRowStride() - i10;
            if (rowStride5 == 0) {
                int i11 = (height * width) / 4;
                buffer5.get(bArr, i, i11);
                buffer6.get(bArr, i + i11, i11);
            } else {
                for (int i12 = 0; i12 < i5; i12++) {
                    buffer5.get(bArr, i, i10);
                    i += i10;
                    if (i12 < i5 - 1) {
                        buffer5.position(buffer5.position() + rowStride5);
                    }
                }
                for (int i13 = 0; i13 < i5; i13++) {
                    buffer6.get(bArr, i, i10);
                    i += i10;
                    if (i13 < i5 - 1) {
                        buffer6.position(buffer6.position() + rowStride5);
                    }
                }
            }
            Mat mat4 = new Mat(i6, width, ez.a);
            mat4.i(0, 0, bArr);
            Imgproc.b(mat4, this.b, 104, 4);
            return this.b;
        }

        public void c() {
            this.b.j();
            this.c.j();
        }
    }

    public static class e implements CameraBridgeViewBase.f {
        @Override // org.opencv.android.CameraBridgeViewBase.f
        public int a(Object obj) {
            return ((Size) obj).getHeight();
        }

        @Override // org.opencv.android.CameraBridgeViewBase.f
        public int b(Object obj) {
            return ((Size) obj).getWidth();
        }
    }

    public JavaCamera2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = 35;
        this.z = new Size(-1, -1);
        this.C = new a();
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    public boolean d(int i, int i2) throws InterruptedException, CameraAccessException {
        StringBuilder sb = new StringBuilder();
        sb.append("setCameraPreviewSize(");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append(")");
        s();
        r();
        try {
            boolean zP = p(i, i2);
            this.f = this.z.getWidth();
            this.g = this.z.getHeight();
            if (getLayoutParams().width == -1 && getLayoutParams().height == -1) {
                this.m = Math.min(i2 / this.g, i / this.f);
            } else {
                this.m = 0.0f;
            }
            a();
            if (!zP) {
                return true;
            }
            if (this.w != null) {
                this.w.close();
                this.w = null;
            }
            q();
            return true;
        } catch (RuntimeException e2) {
            throw new RuntimeException("Interrupted while setCameraPreviewSize.", e2);
        }
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    public void f() throws InterruptedException {
        try {
            CameraDevice cameraDevice = this.v;
            this.v = null;
            CameraCaptureSession cameraCaptureSession = this.w;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
                this.w = null;
            }
            if (cameraDevice != null) {
                cameraDevice.close();
            }
            t();
            ImageReader imageReader = this.t;
            if (imageReader != null) {
                imageReader.close();
                this.t = null;
            }
        } catch (Throwable th) {
            t();
            ImageReader imageReader2 = this.t;
            if (imageReader2 != null) {
                imageReader2.close();
                this.t = null;
            }
            throw th;
        }
    }

    public boolean p(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("calcPreviewSize: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        if (this.y == null) {
            return false;
        }
        try {
            u42 u42VarB = b(Arrays.asList(((StreamConfigurationMap) ((CameraManager) getContext().getSystemService("camera")).getCameraCharacteristics(this.y).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(ImageReader.class)), new e(), i, i2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Selected preview size to ");
            sb2.append(Integer.valueOf((int) u42VarB.a));
            sb2.append("x");
            sb2.append(Integer.valueOf((int) u42VarB.b));
            if (this.z.getWidth() == u42VarB.a && this.z.getHeight() == u42VarB.b) {
                return false;
            }
            this.z = new Size((int) u42VarB.a, (int) u42VarB.b);
            return true;
        } catch (CameraAccessException | IllegalArgumentException | SecurityException unused) {
            return false;
        }
    }

    public final void q() throws CameraAccessException {
        int width = this.z.getWidth();
        int height = this.z.getHeight();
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
            if (this.v != null && this.w == null) {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(width, height, this.u, 2);
                this.t = imageReaderNewInstance;
                imageReaderNewInstance.setOnImageAvailableListener(new b(), this.B);
                Surface surface = this.t.getSurface();
                CaptureRequest.Builder builderCreateCaptureRequest = this.v.createCaptureRequest(1);
                this.x = builderCreateCaptureRequest;
                builderCreateCaptureRequest.addTarget(surface);
                this.v.createCaptureSession(Arrays.asList(surface), new c(), null);
            }
        } catch (CameraAccessException unused) {
        }
    }

    public boolean r() throws CameraAccessException {
        CameraManager cameraManager = (CameraManager) getContext().getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (cameraIdList.length == 0) {
                return false;
            }
            if (this.p != -1) {
                for (String str : cameraIdList) {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    if ((this.p == 99 && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 1) || (this.p == 98 && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                        this.y = str;
                        break;
                    }
                }
            } else {
                this.y = cameraIdList[0];
            }
            if (this.y != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Opening camera: ");
                sb.append(this.y);
                cameraManager.openCamera(this.y, this.C, this.B);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Trying to open camera with the value (");
                sb2.append(this.p);
                sb2.append(")");
                int i = this.p;
                if (i >= cameraIdList.length) {
                    throw new CameraAccessException(2);
                }
                String str2 = cameraIdList[i];
                this.y = str2;
                cameraManager.openCamera(str2, this.C, this.B);
            }
            return true;
        } catch (CameraAccessException | IllegalArgumentException | SecurityException unused) {
            return false;
        }
    }

    public final void s() throws InterruptedException {
        t();
        HandlerThread handlerThread = new HandlerThread("OpenCVCameraBackground");
        this.A = handlerThread;
        handlerThread.start();
        this.B = new Handler(this.A.getLooper());
    }

    public final void t() throws InterruptedException {
        HandlerThread handlerThread = this.A;
        if (handlerThread == null) {
            return;
        }
        handlerThread.quitSafely();
        try {
            this.A.join();
            this.A = null;
            this.B = null;
        } catch (InterruptedException unused) {
        }
    }
}
