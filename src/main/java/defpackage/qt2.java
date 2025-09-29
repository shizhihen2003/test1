package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class qt2 extends View {
    public Bitmap a;
    public Bitmap b;
    public Bitmap c;
    public Bitmap d;
    public Paint e;
    public boolean f;
    public int g;
    public int i;
    public int j;
    public int m;
    public int n;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public float u;
    public float v;
    public boolean w;

    public qt2(Context context) {
        InputStream inputStream;
        InputStream inputStreamOpen;
        super(context);
        this.e = new Paint();
        this.f = false;
        this.g = 0;
        this.i = 0;
        this.j = 0;
        this.m = 10;
        this.n = 0;
        this.p = 0;
        this.q = 10;
        this.r = 8;
        this.s = 0;
        this.t = false;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = true;
        AssetManager assets = context.getResources().getAssets();
        InputStream inputStreamOpen2 = null;
        try {
            inputStreamOpen = assets.open("ap2d.data");
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            this.c = bitmapDecodeStream;
            this.a = ut2.d(bitmapDecodeStream, z33.a);
            inputStreamOpen.close();
            inputStreamOpen2 = assets.open("ap12d.data");
            Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpen2);
            this.d = bitmapDecodeStream2;
            this.b = ut2.d(bitmapDecodeStream2, z33.a);
            inputStreamOpen2.close();
            this.i = this.b.getWidth();
            this.g = this.b.getHeight();
            this.e.setAntiAlias(true);
            this.e.setColor(-16777216);
            this.e.setStyle(Paint.Style.STROKE);
            try {
                inputStreamOpen.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                inputStreamOpen2.close();
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen2;
            inputStreamOpen2 = inputStreamOpen;
            try {
                mw2.o(th, "WaterMarkerView", "create");
                th.printStackTrace();
                if (inputStreamOpen2 != null) {
                    try {
                        inputStreamOpen2.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
            } finally {
            }
        }
    }

    public final void a(int i) {
        this.p = 0;
        this.j = i;
        e();
    }

    public final void b(boolean z) {
        try {
            this.f = z;
            if (z) {
                this.e.setColor(-1);
            } else {
                this.e.setColor(-16777216);
            }
            invalidate();
        } catch (Throwable th) {
            mw2.o(th, "WaterMarkerView", "changeBitmap");
            th.printStackTrace();
        }
    }

    public final void c() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.a = null;
            this.b = null;
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
                this.c = null;
            }
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
                this.d = null;
            }
            this.e = null;
        } catch (Throwable th) {
            mw2.o(th, "WaterMarkerView", "destory");
            th.printStackTrace();
        }
    }

    public final Point d() {
        return new Point(this.m, this.n - 2);
    }

    public final void e() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        g();
        postInvalidate();
    }

    public final Bitmap f() {
        return this.f ? this.b : this.a;
    }

    public final void g() {
        int i = this.p;
        if (i == 0) {
            i();
        } else if (i == 2) {
            h();
        }
        this.m = this.q;
        int height = (getHeight() - this.r) - this.g;
        this.n = height;
        if (this.m < 0) {
            this.m = 0;
        }
        if (height < 0) {
            this.n = 0;
        }
    }

    public final void h() {
        if (this.w) {
            this.q = (int) (getWidth() * this.u);
        } else {
            this.q = (int) ((getWidth() * this.u) - this.i);
        }
        this.r = (int) (getHeight() * this.v);
    }

    public final void i() {
        int i = this.j;
        if (i == 1) {
            this.q = (getWidth() - this.i) / 2;
        } else if (i == 2) {
            this.q = (getWidth() - this.i) - 10;
        } else {
            this.q = 10;
        }
        this.r = 8;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        try {
            if (getWidth() == 0 || getHeight() == 0 || this.b == null) {
                return;
            }
            if (!this.t) {
                g();
                this.t = true;
            }
            canvas.drawBitmap(f(), this.m, this.n, this.e);
        } catch (Throwable th) {
            mw2.o(th, "WaterMarkerView", "onDraw");
            th.printStackTrace();
        }
    }
}
