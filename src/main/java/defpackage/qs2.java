package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import cn.leancloud.LCException;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class qs2 implements vr2 {
    public static int w;
    public int d;
    public String e;
    public LatLng f;
    public LatLng g;
    public String h;
    public String i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    public ls2 n;
    public Object o;
    public boolean p;
    public a q;
    public int s;
    public int t;
    public float u;
    public int v;
    public int a = 0;
    public float b = 0.0f;
    public CopyOnWriteArrayList c = null;
    public boolean r = false;

    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                setName("MarkerThread");
                while (!Thread.currentThread().isInterrupted() && qs2.this.c != null && qs2.this.c.size() > 1) {
                    if (qs2.this.a == qs2.this.c.size() - 1) {
                        qs2.D(qs2.this);
                    } else {
                        qs2.F(qs2.this);
                    }
                    qs2.this.n.d().postInvalidate();
                    try {
                        Thread.sleep(qs2.this.d * LCException.LINKED_ID_MISSING);
                    } catch (InterruptedException e) {
                        ut2.j(e, "MarkerDelegateImp", "run");
                    }
                    if (qs2.this.c == null) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public /* synthetic */ a(qs2 qs2Var, byte b) {
            this();
        }
    }

    public qs2(MarkerOptions markerOptions, ls2 ls2Var) {
        this.d = 20;
        this.j = 0.5f;
        this.k = 1.0f;
        this.l = false;
        this.m = true;
        this.p = false;
        this.n = ls2Var;
        this.p = markerOptions.q();
        this.u = markerOptions.m();
        if (markerOptions.j() != null) {
            if (this.p) {
                try {
                    double[] dArrB = m23.b(markerOptions.j().b, markerOptions.j().a);
                    this.g = new LatLng(dArrB[1], dArrB[0]);
                } catch (Exception e) {
                    ut2.j(e, "MarkerDelegateImp", "MarkerDelegateImp");
                    this.g = markerOptions.j();
                }
            }
            this.f = markerOptions.j();
        }
        this.j = markerOptions.e();
        this.k = markerOptions.f();
        this.m = markerOptions.r();
        this.i = markerOptions.k();
        this.h = markerOptions.l();
        this.l = markerOptions.p();
        this.d = markerOptions.i();
        this.e = getId();
        B(markerOptions.h());
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() != 0) {
            return;
        }
        A(markerOptions.g());
    }

    public static /* synthetic */ int D(qs2 qs2Var) {
        qs2Var.a = 0;
        return 0;
    }

    public static /* synthetic */ int F(qs2 qs2Var) {
        int i = qs2Var.a;
        qs2Var.a = i + 1;
        return i;
    }

    public static String y(String str) {
        w++;
        return str + w;
    }

    public final void A(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            E();
            this.c.add(bitmapDescriptor.clone());
        }
        this.n.d().postInvalidate();
    }

    public final void B(ArrayList arrayList) {
        try {
            E();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) it.next();
                    if (bitmapDescriptor != null) {
                        this.c.add(bitmapDescriptor.clone());
                    }
                }
                if (arrayList.size() > 1 && this.q == null) {
                    a aVar = new a(this, (byte) 0);
                    this.q = aVar;
                    aVar.start();
                }
            }
            this.n.d().postInvalidate();
        } catch (Throwable th) {
            ut2.j(th, "MarkerDelegateImp", "setBitmapDescriptor");
        }
    }

    public final void E() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList == null) {
            this.c = new CopyOnWriteArrayList();
        } else {
            copyOnWriteArrayList.clear();
        }
    }

    public final yr2 G() {
        if (f() == null) {
            return null;
        }
        yr2 yr2Var = new yr2();
        try {
            sr2 sr2Var = this.p ? new sr2((int) (o().a * 1000000.0d), (int) (o().b * 1000000.0d)) : new sr2((int) (f().a * 1000000.0d), (int) (f().b * 1000000.0d));
            Point point = new Point();
            this.n.d().c().b(sr2Var, point);
            yr2Var.a = point.x;
            yr2Var.b = point.y;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return yr2Var;
    }

    public final yr2 H() {
        yr2 yr2VarG = G();
        if (yr2VarG == null) {
            return null;
        }
        return yr2VarG;
    }

    public final BitmapDescriptor K() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        if (copyOnWriteArrayList.size() == 0) {
            E();
            this.c.add(sd.b());
        } else if (this.c.get(0) == null) {
            this.c.clear();
            return K();
        }
        return (BitmapDescriptor) this.c.get(0);
    }

    public final float L() {
        return this.j;
    }

    public final int M() {
        if (K() != null) {
            return K().d();
        }
        return 0;
    }

    public final float N() {
        return this.k;
    }

    public final boolean O() {
        return this.n.t(this);
    }

    @Override // defpackage.vr2
    public final Rect a() {
        yr2 yr2VarH = H();
        if (yr2VarH == null) {
            return new Rect(0, 0, 0, 0);
        }
        try {
            int width = getWidth();
            int iM = M();
            Rect rect = new Rect();
            if (this.b == 0.0f) {
                int i = yr2VarH.b;
                float f = iM;
                float f2 = this.k;
                rect.top = (int) (i - (f * f2));
                int i2 = yr2VarH.a;
                float f3 = this.j;
                float f4 = width;
                rect.left = (int) (i2 - (f3 * f4));
                rect.bottom = (int) (i + (f * (1.0f - f2)));
                rect.right = (int) (i2 + ((1.0f - f3) * f4));
            } else {
                float f5 = width;
                float f6 = iM;
                yr2 yr2VarX = x((-this.j) * f5, (this.k - 1.0f) * f6);
                yr2 yr2VarX2 = x((-this.j) * f5, this.k * f6);
                yr2 yr2VarX3 = x((1.0f - this.j) * f5, this.k * f6);
                yr2 yr2VarX4 = x((1.0f - this.j) * f5, (this.k - 1.0f) * f6);
                rect.top = yr2VarH.b - Math.max(yr2VarX.b, Math.max(yr2VarX2.b, Math.max(yr2VarX3.b, yr2VarX4.b)));
                rect.left = yr2VarH.a + Math.min(yr2VarX.a, Math.min(yr2VarX2.a, Math.min(yr2VarX3.a, yr2VarX4.a)));
                rect.bottom = yr2VarH.b - Math.min(yr2VarX.b, Math.min(yr2VarX2.b, Math.min(yr2VarX3.b, yr2VarX4.b)));
                rect.right = yr2VarH.a + Math.max(yr2VarX.a, Math.max(yr2VarX2.a, Math.max(yr2VarX3.a, yr2VarX4.a)));
            }
            return rect;
        } catch (Throwable th) {
            ut2.j(th, "MarkerDelegateImp", "getRect");
            return new Rect(0, 0, 0, 0);
        }
    }

    @Override // defpackage.vr2
    public final or2 b() {
        or2 or2Var = new or2();
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
            or2Var.a = getWidth() * this.j;
            or2Var.b = M() * this.k;
        }
        return or2Var;
    }

    @Override // defpackage.vr2
    public final void c(Canvas canvas) {
        if (!this.m || f() == null || K() == null) {
            return;
        }
        yr2 yr2Var = k() ? new yr2(this.s, this.t) : H();
        ArrayList arrayListV = v();
        if (arrayListV == null) {
            return;
        }
        Bitmap bitmapC = arrayListV.size() > 1 ? ((BitmapDescriptor) arrayListV.get(this.a)).c() : arrayListV.size() == 1 ? ((BitmapDescriptor) arrayListV.get(0)).c() : null;
        if (bitmapC == null || bitmapC.isRecycled()) {
            return;
        }
        canvas.save();
        canvas.rotate(this.b, yr2Var.a, yr2Var.b);
        canvas.drawBitmap(bitmapC, yr2Var.a - (L() * bitmapC.getWidth()), yr2Var.b - (N() * bitmapC.getHeight()), (Paint) null);
        canvas.restore();
    }

    @Override // defpackage.mn0
    public final int d() {
        return super.hashCode();
    }

    @Override // defpackage.mn0
    public final void destroy() {
        m03 m03Var;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Bitmap bitmapC;
        try {
            copyOnWriteArrayList = this.c;
        } catch (Exception e) {
            ut2.j(e, "MarkerDelegateImp", "destroy");
        }
        if (copyOnWriteArrayList == null) {
            this.f = null;
            this.o = null;
            this.q = null;
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) it.next();
            if (bitmapDescriptor != null && (bitmapC = bitmapDescriptor.c()) != null) {
                bitmapC.recycle();
            }
        }
        this.c = null;
        this.f = null;
        this.o = null;
        this.q = null;
        ls2 ls2Var = this.n;
        if (ls2Var == null || (m03Var = ls2Var.a) == null) {
            return;
        }
        m03Var.postInvalidate();
    }

    @Override // defpackage.wr2
    public final float e() {
        return this.u;
    }

    @Override // defpackage.mn0
    public final LatLng f() {
        if (!this.r) {
            return this.f;
        }
        or2 or2Var = new or2();
        this.n.a.T(this.s, this.t, or2Var);
        return new LatLng(or2Var.b, or2Var.a);
    }

    @Override // defpackage.mn0
    public final boolean g(mn0 mn0Var) {
        return equals(mn0Var) || mn0Var.getId().equals(getId());
    }

    @Override // defpackage.mn0
    public final String getId() {
        if (this.e == null) {
            this.e = y("Marker");
        }
        return this.e;
    }

    @Override // defpackage.mn0
    public final String getTitle() {
        return this.h;
    }

    @Override // defpackage.mn0
    public final int getWidth() {
        if (K() != null) {
            return K().e();
        }
        return 0;
    }

    @Override // defpackage.mn0
    public final void h() {
        if (isVisible()) {
            this.n.p(this);
        }
    }

    @Override // defpackage.mn0
    public final void i(float f, float f2) {
        if (this.j == f && this.k == f2) {
            return;
        }
        this.j = f;
        this.k = f2;
        if (O()) {
            this.n.r(this);
            this.n.p(this);
        }
        this.n.d().postInvalidate();
    }

    @Override // defpackage.mn0
    public final boolean isVisible() {
        return this.m;
    }

    @Override // defpackage.mn0
    public final void j(String str) {
        this.h = str;
    }

    @Override // defpackage.mn0
    public final boolean k() {
        return this.r;
    }

    @Override // defpackage.mn0
    public final void l(Object obj) {
        this.o = obj;
    }

    @Override // defpackage.mn0
    public final void m(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = this.c;
                if (copyOnWriteArrayList == null) {
                    return;
                }
                copyOnWriteArrayList.clear();
                this.c.add(bitmapDescriptor);
                if (O()) {
                    this.n.r(this);
                    this.n.p(this);
                }
                this.n.d().postInvalidate();
            } catch (Throwable th) {
                ut2.j(th, "MarkerDelegateImp", "setIcon");
            }
        }
    }

    @Override // defpackage.mn0
    public final boolean n() {
        return this.l;
    }

    @Override // defpackage.mn0
    public final LatLng o() {
        if (!this.r) {
            return this.p ? this.g : this.f;
        }
        or2 or2Var = new or2();
        this.n.a.T(this.s, this.t, or2Var);
        return new LatLng(or2Var.b, or2Var.a);
    }

    @Override // defpackage.mn0
    public final void p(String str) {
        this.i = str;
    }

    @Override // defpackage.vr2
    public final void q(LatLng latLng) {
        if (this.p) {
            this.g = latLng;
        } else {
            this.f = latLng;
        }
        try {
            Point pointA = this.n.d().w0().a(latLng);
            this.s = pointA.x;
            this.t = pointA.y;
        } catch (Throwable th) {
            ut2.j(th, "MarkerDelegateImp", "setOffSetPosition");
        }
    }

    @Override // defpackage.mn0
    public final void r(float f) {
        this.b = (((-f) % 360.0f) + 360.0f) % 360.0f;
        if (O()) {
            this.n.r(this);
            this.n.p(this);
        }
        this.n.d().postInvalidate();
    }

    @Override // defpackage.mn0
    public final boolean remove() {
        return this.n.k(this);
    }

    @Override // defpackage.mn0
    public final void s(float f) {
        this.u = f;
        this.n.o();
    }

    @Override // defpackage.mn0
    public final void setVisible(boolean z) {
        this.m = z;
        if (!z && O()) {
            this.n.r(this);
        }
        this.n.d().postInvalidate();
    }

    @Override // defpackage.wr2
    public final void t(int i) {
        this.v = i;
    }

    @Override // defpackage.mn0
    public final String u() {
        return this.i;
    }

    @Override // defpackage.mn0
    public final ArrayList v() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) it.next();
            if (bitmapDescriptor != null) {
                arrayList.add(bitmapDescriptor);
            }
        }
        return arrayList;
    }

    @Override // defpackage.mn0
    public final void w(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        if (this.p) {
            try {
                double[] dArrB = m23.b(latLng.b, latLng.a);
                this.g = new LatLng(dArrB[1], dArrB[0]);
            } catch (Exception e) {
                ut2.j(e, "MarkerDelegateImp", "setPosition");
                this.g = latLng;
            }
        }
        this.r = false;
        this.f = latLng;
        this.n.d().postInvalidate();
    }

    public final yr2 x(float f, float f2) {
        yr2 yr2Var = new yr2();
        double d = f;
        double d2 = (float) ((this.b * 3.141592653589793d) / 180.0d);
        double d3 = f2;
        yr2Var.a = (int) ((Math.cos(d2) * d) + (Math.sin(d2) * d3));
        yr2Var.b = (int) ((d3 * Math.cos(d2)) - (d * Math.sin(d2)));
        return yr2Var;
    }
}
