package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class es2 extends fs2 {
    public ns2 b;
    public String c = "LayerPropertys";
    public String d = "";
    public int e = 19;
    public int f = 3;
    public boolean g = true;
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public boolean k = true;
    public long l = 0;
    public ot2 m = null;
    public int n = -1;
    public String o = "";
    public ss2 p = null;
    public qr2 q = null;
    public dt2 r = null;

    public es2(ns2 ns2Var) {
        this.b = ns2Var;
    }

    public final void a(Canvas canvas) {
        int i;
        try {
            dt2 dt2Var = this.r;
            if (dt2Var == null) {
                return;
            }
            Iterator it = dt2Var.iterator();
            while (it.hasNext()) {
                it2 it2Var = (it2) it.next();
                if (it2Var != null && (i = it2Var.i) >= 0) {
                    Bitmap bitmapC = this.p.c(i);
                    PointF pointFD = this.b.d(it2Var.b, it2Var.c);
                    if (bitmapC != null && pointFD != null) {
                        float f = pointFD.x;
                        int i2 = this.b.a;
                        canvas.drawBitmap(bitmapC, (Rect) null, new RectF(pointFD.x, pointFD.y, f + i2, pointFD.y + i2), (Paint) null);
                    }
                }
            }
        } catch (Throwable th) {
            ut2.j(th, this.c, "drawLayer");
        }
    }

    public final void b(boolean z) {
        this.h = z;
        if (z) {
            this.a.j();
        } else {
            this.p.d();
            this.a.b();
        }
    }

    public final boolean c() {
        return this.h;
    }

    public final void d() {
        this.a.k();
        this.q.d(null);
        this.p.d();
        this.r.clear();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof es2) {
            return this.d.equals(((es2) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return this.n;
    }

    public final String toString() {
        return this.d;
    }
}
