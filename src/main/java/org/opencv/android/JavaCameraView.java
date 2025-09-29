package org.opencv.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.AttributeSet;
import org.opencv.android.CameraBridgeViewBase;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;

/* loaded from: classes3.dex */
public class JavaCameraView extends CameraBridgeViewBase implements Camera.PreviewCallback {
    public SurfaceTexture A;
    public int B;
    public boolean C;
    public byte[] t;
    public Mat[] u;
    public int v;
    public Thread w;
    public boolean x;
    public Camera y;
    public b[] z;

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            do {
                synchronized (JavaCameraView.this) {
                    while (!JavaCameraView.this.C && !JavaCameraView.this.x) {
                        try {
                            JavaCameraView.this.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    z = false;
                    if (JavaCameraView.this.C) {
                        JavaCameraView javaCameraView = JavaCameraView.this;
                        javaCameraView.v = 1 - javaCameraView.v;
                        JavaCameraView.this.C = false;
                        z = true;
                    }
                }
                if (!JavaCameraView.this.x && z && !JavaCameraView.this.u[1 - JavaCameraView.this.v].e()) {
                    JavaCameraView javaCameraView2 = JavaCameraView.this;
                    javaCameraView2.e(javaCameraView2.z[1 - javaCameraView2.v]);
                }
            } while (!JavaCameraView.this.x);
        }

        public a() {
        }
    }

    public class b implements CameraBridgeViewBase.b {
        public Mat a;
        public Mat b = new Mat();
        public int c;
        public int d;

        public b(Mat mat, int i, int i2) {
            this.c = i;
            this.d = i2;
            this.a = mat;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.b
        public Mat a() {
            return this.a.m(0, this.d, 0, this.c);
        }

        @Override // org.opencv.android.CameraBridgeViewBase.b
        public Mat b() {
            if (JavaCameraView.this.B == 17) {
                Imgproc.b(this.a, this.b, 96, 4);
            } else {
                if (JavaCameraView.this.B != 842094169) {
                    throw new IllegalArgumentException("Preview Format can be NV21 or YV12");
                }
                Imgproc.b(this.a, this.b, 100, 4);
            }
            return this.b;
        }

        public void c() {
            this.b.j();
        }
    }

    public static class c implements CameraBridgeViewBase.f {
        @Override // org.opencv.android.CameraBridgeViewBase.f
        public int a(Object obj) {
            return ((Camera.Size) obj).height;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.f
        public int b(Object obj) {
            return ((Camera.Size) obj).width;
        }
    }

    public JavaCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = 0;
        this.B = 17;
        this.C = false;
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    public boolean d(int i, int i2) {
        if (!v(i, i2)) {
            return false;
        }
        this.C = false;
        this.x = false;
        Thread thread = new Thread(new a());
        this.w = thread;
        thread.start();
        return true;
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    public void f() {
        try {
            try {
                this.x = true;
                synchronized (this) {
                    notify();
                }
                Thread thread = this.w;
                if (thread != null) {
                    thread.join();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            w();
            this.C = false;
        } finally {
            this.w = null;
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        synchronized (this) {
            this.u[this.v].i(0, 0, bArr);
            this.C = true;
            notify();
        }
        Camera camera2 = this.y;
        if (camera2 != null) {
            camera2.addCallbackBuffer(this.t);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea A[Catch: all -> 0x0012, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:7:0x000b, B:13:0x0027, B:16:0x002d, B:18:0x0033, B:19:0x0049, B:25:0x006f, B:22:0x0052, B:52:0x00e6, B:54:0x00ea, B:56:0x00ec, B:58:0x00f6, B:60:0x0109, B:62:0x0111, B:64:0x011b, B:66:0x0123, B:68:0x012b, B:70:0x0135, B:72:0x013f, B:77:0x014d, B:80:0x0158, B:82:0x0164, B:84:0x01a0, B:85:0x01a3, B:87:0x01a9, B:89:0x01b1, B:90:0x01b6, B:92:0x01d9, B:94:0x01e1, B:96:0x01f5, B:98:0x01f9, B:99:0x0200, B:95:0x01f2, B:81:0x015e, B:102:0x0282, B:101:0x027f, B:28:0x0078, B:29:0x007e, B:31:0x0084, B:34:0x008c, B:47:0x00af, B:48:0x00c5, B:51:0x00cd, B:36:0x0091, B:37:0x0097, B:39:0x009d, B:42:0x00a6, B:12:0x0016), top: B:106:0x0002, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a0 A[Catch: all -> 0x0012, Exception -> 0x014a, TryCatch #2 {Exception -> 0x014a, blocks: (B:56:0x00ec, B:58:0x00f6, B:60:0x0109, B:62:0x0111, B:64:0x011b, B:66:0x0123, B:68:0x012b, B:70:0x0135, B:72:0x013f, B:77:0x014d, B:80:0x0158, B:82:0x0164, B:84:0x01a0, B:85:0x01a3, B:87:0x01a9, B:89:0x01b1, B:90:0x01b6, B:92:0x01d9, B:94:0x01e1, B:96:0x01f5, B:98:0x01f9, B:99:0x0200, B:95:0x01f2, B:81:0x015e), top: B:109:0x00ec, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f9 A[Catch: all -> 0x0012, Exception -> 0x014a, TryCatch #2 {Exception -> 0x014a, blocks: (B:56:0x00ec, B:58:0x00f6, B:60:0x0109, B:62:0x0111, B:64:0x011b, B:66:0x0123, B:68:0x012b, B:70:0x0135, B:72:0x013f, B:77:0x014d, B:80:0x0158, B:82:0x0164, B:84:0x01a0, B:85:0x01a3, B:87:0x01a9, B:89:0x01b1, B:90:0x01b6, B:92:0x01d9, B:94:0x01e1, B:96:0x01f5, B:98:0x01f9, B:99:0x0200, B:95:0x01f2, B:81:0x015e), top: B:109:0x00ec, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean v(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.opencv.android.JavaCameraView.v(int, int):boolean");
    }

    public void w() {
        synchronized (this) {
            try {
                Camera camera = this.y;
                if (camera != null) {
                    camera.stopPreview();
                    this.y.setPreviewCallback(null);
                    this.y.release();
                }
                this.y = null;
                Mat[] matArr = this.u;
                if (matArr != null) {
                    matArr[0].j();
                    this.u[1].j();
                }
                b[] bVarArr = this.z;
                if (bVarArr != null) {
                    bVarArr[0].c();
                    this.z[1].c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
