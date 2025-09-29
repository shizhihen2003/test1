package org.opencv.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import defpackage.rg0;
import defpackage.u42;
import java.util.List;
import org.opencv.R$styleable;
import org.opencv.core.Mat;

/* loaded from: classes3.dex */
public abstract class CameraBridgeViewBase extends SurfaceView implements SurfaceHolder.Callback {
    public int a;
    public Bitmap b;
    public c c;
    public boolean d;
    public final Object e;
    public int f;
    public int g;
    public int i;
    public int j;
    public float m;
    public int n;
    public int p;
    public boolean q;
    public boolean r;
    public rg0 s;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            ((Activity) CameraBridgeViewBase.this.getContext()).finish();
        }
    }

    public interface b {
        Mat a();

        Mat b();
    }

    public interface c {
        void a();

        void b(int i, int i2);

        Mat c(b bVar);
    }

    public interface d {
    }

    public class e implements c {
        public int a = 1;

        public e(d dVar) {
        }

        @Override // org.opencv.android.CameraBridgeViewBase.c
        public void a() {
            throw null;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.c
        public void b(int i, int i2) {
            throw null;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.c
        public Mat c(b bVar) {
            int i = this.a;
            if (i == 1) {
                bVar.b();
                throw null;
            }
            if (i != 2) {
                return null;
            }
            bVar.a();
            throw null;
        }

        public void d(int i) {
            this.a = i;
        }
    }

    public interface f {
        int a(Object obj);

        int b(Object obj);
    }

    public CameraBridgeViewBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.e = new Object();
        this.m = 0.0f;
        this.n = 1;
        this.p = -1;
        this.r = false;
        this.s = null;
        int attributeCount = attributeSet.getAttributeCount();
        StringBuilder sb = new StringBuilder();
        sb.append("Attr count: ");
        sb.append(Integer.valueOf(attributeCount));
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CameraBridgeViewBase);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.CameraBridgeViewBase_show_fps, false)) {
            g();
        }
        this.p = typedArrayObtainStyledAttributes.getInt(R$styleable.CameraBridgeViewBase_camera_id, -1);
        getHolder().addCallback(this);
        this.j = -1;
        this.i = -1;
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a() {
        this.b = Bitmap.createBitmap(this.f, this.g, Bitmap.Config.ARGB_8888);
    }

    public u42 b(List list, f fVar, int i, int i2) {
        int i3 = this.j;
        if (i3 != -1 && i3 < i) {
            i = i3;
        }
        int i4 = this.i;
        if (i4 != -1 && i4 < i2) {
            i2 = i4;
        }
        int iB = 0;
        int iA = 0;
        for (Object obj : list) {
            int iB2 = fVar.b(obj);
            int iA2 = fVar.a(obj);
            StringBuilder sb = new StringBuilder();
            sb.append("trying size: ");
            sb.append(iB2);
            sb.append("x");
            sb.append(iA2);
            if (iB2 <= i && iA2 <= i2 && iB2 >= iB && iA2 >= iA) {
                iA = iA2;
                iB = iB2;
            }
        }
        if ((iB == 0 || iA == 0) && list.size() > 0) {
            Object obj2 = list.get(0);
            iB = fVar.b(obj2);
            iA = fVar.a(obj2);
        }
        return new u42(iB, iA);
    }

    public final void c() {
        int i = (this.q && this.r && this.d && getVisibility() == 0) ? 1 : 0;
        int i2 = this.a;
        if (i != i2) {
            m(i2);
            this.a = i;
            l(i);
        }
    }

    public abstract boolean d(int i, int i2);

    public void e(b bVar) {
        Canvas canvasLockCanvas;
        c cVar = this.c;
        Mat matC = cVar != null ? cVar.c(bVar) : bVar.b();
        if (matC != null) {
            try {
                Utils.c(matC, this.b);
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder();
                sb.append("Mat type: ");
                sb.append(matC);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Bitmap type: ");
                sb2.append(this.b.getWidth());
                sb2.append("*");
                sb2.append(this.b.getHeight());
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Utils.matToBitmap() throws an exception: ");
                sb3.append(e2.getMessage());
                return;
            }
        }
        if (this.b == null || (canvasLockCanvas = getHolder().lockCanvas()) == null) {
            return;
        }
        canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
        if (this.m != 0.0f) {
            canvasLockCanvas.drawBitmap(this.b, new Rect(0, 0, this.b.getWidth(), this.b.getHeight()), new Rect((int) ((canvasLockCanvas.getWidth() - (this.m * this.b.getWidth())) / 2.0f), (int) ((canvasLockCanvas.getHeight() - (this.m * this.b.getHeight())) / 2.0f), (int) (((canvasLockCanvas.getWidth() - (this.m * this.b.getWidth())) / 2.0f) + (this.m * this.b.getWidth())), (int) (((canvasLockCanvas.getHeight() - (this.m * this.b.getHeight())) / 2.0f) + (this.m * this.b.getHeight()))), (Paint) null);
        } else {
            canvasLockCanvas.drawBitmap(this.b, new Rect(0, 0, this.b.getWidth(), this.b.getHeight()), new Rect((canvasLockCanvas.getWidth() - this.b.getWidth()) / 2, (canvasLockCanvas.getHeight() - this.b.getHeight()) / 2, ((canvasLockCanvas.getWidth() - this.b.getWidth()) / 2) + this.b.getWidth(), ((canvasLockCanvas.getHeight() - this.b.getHeight()) / 2) + this.b.getHeight()), (Paint) null);
        }
        rg0 rg0Var = this.s;
        if (rg0Var != null) {
            rg0Var.c();
            this.s.a(canvasLockCanvas, 20.0f, 30.0f);
        }
        getHolder().unlockCanvasAndPost(canvasLockCanvas);
    }

    public abstract void f();

    public void g() {
        if (this.s == null) {
            rg0 rg0Var = new rg0();
            this.s = rg0Var;
            rg0Var.d(this.f, this.g);
        }
    }

    public final void h() {
        if (d(getWidth(), getHeight())) {
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getContext()).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setMessage("It seems that your device does not support camera (or it is locked). Application will be closed.");
        alertDialogCreate.setButton(-3, "OK", new a());
        alertDialogCreate.show();
    }

    public final void i() {
    }

    public final void j() {
        f();
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public final void k() {
    }

    public final void l(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("call processEnterState: ");
        sb.append(i);
        if (i == 0) {
            i();
            c cVar = this.c;
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        h();
        c cVar2 = this.c;
        if (cVar2 != null) {
            cVar2.b(this.f, this.g);
        }
    }

    public final void m(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("call processExitState: ");
        sb.append(i);
        if (i == 0) {
            k();
        } else {
            if (i != 1) {
                return;
            }
            j();
        }
    }

    public void n() {
        synchronized (this.e) {
            this.r = true;
            c();
        }
    }

    public void setCameraIndex(int i) {
        this.p = i;
    }

    public void setCvCameraViewListener(c cVar) {
        this.c = cVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        synchronized (this.e) {
            try {
                if (this.d) {
                    this.d = false;
                    c();
                    this.d = true;
                    c();
                } else {
                    this.d = true;
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        synchronized (this.e) {
            this.d = false;
            c();
        }
    }

    public void setCvCameraViewListener(d dVar) {
        e eVar = new e(dVar);
        eVar.d(this.n);
        this.c = eVar;
    }
}
