package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class rd extends AsyncTask {
    public final WeakReference a;
    public Bitmap b;
    public final RectF c;
    public final RectF d;
    public float e;
    public float f;
    public final int g;
    public final int h;
    public final Bitmap.CompressFormat i;
    public final int j;
    public final String k;
    public final String l;
    public final Uri m;
    public final Uri n;
    public final oa0 o;
    public final qd p;
    public int q;
    public int r;
    public int s;
    public int t;

    public rd(Context context, Bitmap bitmap, zq0 zq0Var, py pyVar, qd qdVar) {
        this.a = new WeakReference(context);
        this.b = bitmap;
        this.c = zq0Var.a();
        this.d = zq0Var.c();
        this.e = zq0Var.d();
        this.f = zq0Var.b();
        this.g = pyVar.h();
        this.h = pyVar.i();
        this.i = pyVar.a();
        this.j = pyVar.b();
        this.k = pyVar.f();
        this.l = pyVar.g();
        this.m = pyVar.c();
        this.n = pyVar.d();
        this.o = pyVar.e();
        this.p = qdVar;
    }

    public final void a() {
        if (this.s < 0) {
            this.s = 0;
            this.q = this.b.getWidth();
        }
        if (this.t < 0) {
            this.t = 0;
            this.r = this.b.getHeight();
        }
    }

    public final void b(Context context) throws Throwable {
        boolean zJ = de.j(this.m);
        boolean zJ2 = de.j(this.n);
        if (zJ && zJ2) {
            zp0.c(context, this.q, this.r, this.m, this.n);
            return;
        }
        if (zJ) {
            zp0.d(context, this.q, this.r, this.m, this.l);
        } else if (zJ2) {
            zp0.e(context, new pa0(this.k), this.q, this.r, this.n);
        } else {
            zp0.b(new pa0(this.k), this.q, this.r, this.l);
        }
    }

    public final boolean c() throws Throwable {
        Context context = (Context) this.a.get();
        if (context == null) {
            return false;
        }
        if (this.g > 0 && this.h > 0) {
            float fWidth = this.c.width() / this.e;
            float fHeight = this.c.height() / this.e;
            int i = this.g;
            if (fWidth > i || fHeight > this.h) {
                float fMin = Math.min(i / fWidth, this.h / fHeight);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.b, Math.round(r3.getWidth() * fMin), Math.round(this.b.getHeight() * fMin), false);
                Bitmap bitmap = this.b;
                if (bitmap != bitmapCreateScaledBitmap) {
                    bitmap.recycle();
                }
                this.b = bitmapCreateScaledBitmap;
                this.e /= fMin;
            }
        }
        if (this.f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f, this.b.getWidth() / 2, this.b.getHeight() / 2);
            Bitmap bitmap2 = this.b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), this.b.getHeight(), matrix, true);
            Bitmap bitmap3 = this.b;
            if (bitmap3 != bitmapCreateBitmap) {
                bitmap3.recycle();
            }
            this.b = bitmapCreateBitmap;
        }
        this.s = Math.round((this.c.left - this.d.left) / this.e);
        this.t = Math.round((this.c.top - this.d.top) / this.e);
        this.q = Math.round(this.c.width() / this.e);
        int iRound = Math.round(this.c.height() / this.e);
        this.r = iRound;
        boolean zG = g(this.q, iRound);
        StringBuilder sb = new StringBuilder();
        sb.append("Should crop: ");
        sb.append(zG);
        if (!zG) {
            if (Build.VERSION.SDK_INT < 29 || !de0.j(this.k)) {
                de0.a(this.k, this.l);
            } else {
                de0.v(context.getContentResolver().openInputStream(Uri.parse(this.k)), new FileOutputStream(this.l));
            }
            return false;
        }
        a();
        f(Bitmap.createBitmap(this.b, this.s, this.t, this.q, this.r));
        if (!this.i.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        b(context);
        return true;
    }

    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        if (this.n == null) {
            return new NullPointerException("ImageOutputUri is null");
        }
        try {
            c();
            this.b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        qd qdVar = this.p;
        if (qdVar != null) {
            if (th == null) {
                this.p.a(de.j(this.n) ? this.n : Uri.fromFile(new File(this.l)), this.s, this.t, this.q, this.r);
            } else {
                qdVar.b(th);
            }
        }
    }

    public final void f(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStreamOpenOutputStream;
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(this.n);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            bitmap.compress(this.i, this.j, byteArrayOutputStream);
            outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
            bitmap.recycle();
            de.c(outputStreamOpenOutputStream);
        } catch (IOException e3) {
            e = e3;
            outputStream = outputStreamOpenOutputStream;
            try {
                e.getLocalizedMessage();
                de.c(outputStream);
                de.c(byteArrayOutputStream);
            } catch (Throwable th3) {
                th = th3;
                de.c(outputStream);
                de.c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStream = outputStreamOpenOutputStream;
            de.c(outputStream);
            de.c(byteArrayOutputStream);
            throw th;
        }
        de.c(byteArrayOutputStream);
    }

    public final boolean g(int i, int i2) {
        int iRound = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.g > 0 && this.h > 0) {
            return true;
        }
        float f = iRound;
        return Math.abs(this.c.left - this.d.left) > f || Math.abs(this.c.top - this.d.top) > f || Math.abs(this.c.bottom - this.d.bottom) > f || Math.abs(this.c.right - this.d.right) > f || this.f != 0.0f;
    }
}
