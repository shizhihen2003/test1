package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.RemoteException;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes.dex */
public final class x33 implements ur2 {
    public LatLng a = null;
    public double b = 0.0d;
    public float c = 10.0f;
    public int d = -16777216;
    public int e = 0;
    public float f = 0.0f;
    public boolean g = true;
    public String h;
    public tr2 i;

    public x33(tr2 tr2Var) {
        this.i = tr2Var;
        try {
            this.h = getId();
        } catch (RemoteException e) {
            ut2.j(e, "CircleDelegateImp", "CircleDelegateIme");
        }
    }

    @Override // defpackage.xr2
    public final boolean a() {
        return true;
    }

    @Override // defpackage.wm0
    public final int b() {
        return this.d;
    }

    @Override // defpackage.xr2
    public final void c(Canvas canvas) {
        if (n() == null || this.b <= 0.0d || !isVisible()) {
            return;
        }
        float fC = this.i.a().a.c((float) o());
        LatLng latLng = this.a;
        this.i.c().b(new sr2((int) (latLng.a * 1000000.0d), (int) (latLng.b * 1000000.0d)), new Point());
        Paint paint = new Paint();
        paint.setColor(f());
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(r2.x, r2.y, fC, paint);
        paint.setColor(b());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(m());
        canvas.drawCircle(r2.x, r2.y, fC, paint);
    }

    @Override // defpackage.rn0
    public final int d() {
        return 0;
    }

    @Override // defpackage.rn0
    public final void destroy() {
        this.a = null;
    }

    @Override // defpackage.rn0
    public final float e() {
        return this.f;
    }

    @Override // defpackage.wm0
    public final int f() {
        return this.e;
    }

    @Override // defpackage.wm0
    public final void g(int i) {
        this.d = i;
    }

    @Override // defpackage.rn0
    public final String getId() {
        if (this.h == null) {
            this.h = rr2.b("Circle");
        }
        return this.h;
    }

    @Override // defpackage.rn0
    public final boolean h(rn0 rn0Var) {
        return equals(rn0Var) || rn0Var.getId().equals(getId());
    }

    @Override // defpackage.wm0
    public final void i(LatLng latLng) {
        this.a = latLng;
    }

    @Override // defpackage.rn0
    public final boolean isVisible() {
        return this.g;
    }

    @Override // defpackage.wm0
    public final void j(double d) {
        this.b = d;
    }

    @Override // defpackage.wm0
    public final void k(int i) {
        this.e = i;
    }

    @Override // defpackage.wm0
    public final void l(float f) {
        this.c = f;
    }

    @Override // defpackage.wm0
    public final float m() {
        return this.c;
    }

    public final LatLng n() {
        return this.a;
    }

    public final double o() {
        return this.b;
    }

    public final void p(float f) {
        this.f = f;
        this.i.postInvalidate();
    }

    @Override // defpackage.rn0
    public final void setVisible(boolean z) {
        this.g = z;
        this.i.postInvalidate();
    }
}
