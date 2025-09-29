package defpackage;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.location.Location;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;

/* loaded from: classes.dex */
public final class us2 {
    public tr2 a;
    public q81 b;
    public ds c;
    public MyLocationStyle d;
    public LatLng e;
    public double f;
    public Context g;
    public bt2 h;
    public ValueAnimator t;
    public int i = 1;
    public boolean j = false;
    public final String k = "location_map_gps_locked.png";
    public final String l = "location_map_gps_3d.png";
    public BitmapDescriptor m = null;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public c s = null;
    public Animator.AnimatorListener u = new a();
    public ValueAnimator.AnimatorUpdateListener v = new b();

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            us2.this.k();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                if (us2.this.c != null) {
                    LatLng latLng = (LatLng) valueAnimator.getAnimatedValue();
                    us2.this.c.f(latLng);
                    us2.this.b.k(latLng);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class c implements TypeEvaluator {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d = latLng.a;
            double d2 = f;
            double d3 = d + ((latLng2.a - d) * d2);
            double d4 = latLng.b;
            return new LatLng(d3, d4 + (d2 * (latLng2.b - d4)));
        }
    }

    public us2(tr2 tr2Var, Context context) {
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        this.a = tr2Var;
        this.h = new bt2(applicationContext, tr2Var);
        b(1, true);
    }

    public final void a() {
        m();
        if (this.h != null) {
            h();
            this.h = null;
        }
    }

    public final void b(int i, boolean z) {
        this.i = i;
        this.j = false;
        this.n = false;
        this.q = false;
        this.r = false;
        if (i == 1) {
            this.n = true;
            this.o = true;
            this.p = true;
        } else if (i == 2) {
            this.n = true;
            this.o = false;
            this.p = true;
        }
        if (this.h != null) {
            h();
        }
    }

    public final void c(Location location) {
        if (location == null) {
            return;
        }
        MyLocationStyle myLocationStyle = this.d;
        if (myLocationStyle != null) {
            f(myLocationStyle.i());
            if (!this.d.i()) {
                return;
            }
        }
        this.e = new LatLng(location.getLatitude(), location.getLongitude());
        this.f = location.getAccuracy();
        if (this.b == null && this.c == null) {
            l();
        }
        ds dsVar = this.c;
        if (dsVar != null) {
            try {
                double d = this.f;
                if (d != -1.0d) {
                    dsVar.h(d);
                }
            } catch (Throwable th) {
                mw2.o(th, "MyLocationOverlay", "setCentAndRadius");
                th.printStackTrace();
            }
        }
        i(location.getBearing());
        if (this.e.equals(this.b.c())) {
            k();
        } else {
            e(this.e);
        }
    }

    public final void e(LatLng latLng) {
        LatLng latLngC = this.b.c();
        if (latLngC == null) {
            latLngC = new LatLng(0.0d, 0.0d);
        }
        if (this.s == null) {
            this.s = new c();
        }
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator == null) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new c(), latLngC, latLng);
            this.t = valueAnimatorOfObject;
            valueAnimatorOfObject.addListener(this.u);
            this.t.addUpdateListener(this.v);
            this.t.setDuration(1000L);
        } else {
            valueAnimator.setObjectValues(latLngC, latLng);
            this.t.setEvaluator(this.s);
        }
        if (latLngC.a == 0.0d && latLngC.b == 0.0d) {
            this.t.setDuration(1L);
        } else {
            this.t.setDuration(1000L);
        }
        this.t.start();
    }

    public final void f(boolean z) {
        ds dsVar = this.c;
        if (dsVar != null && dsVar.e() != z) {
            this.c.k(z);
        }
        q81 q81Var = this.b;
        if (q81Var == null || q81Var.f() == z) {
            return;
        }
        this.b.o(z);
    }

    public final void h() {
        this.h.c();
    }

    public final void i(float f) {
        if (this.p) {
            float f2 = f % 360.0f;
            if (f2 > 180.0f) {
                f2 -= 360.0f;
            } else if (f2 < -180.0f) {
                f2 += 360.0f;
            }
            q81 q81Var = this.b;
            if (q81Var != null) {
                q81Var.l(-f2);
            }
        }
    }

    public final void k() {
        if (this.n) {
            if (this.o && this.j) {
                return;
            }
            this.j = true;
            try {
                this.a.v(un.a(this.e));
            } catch (Throwable th) {
                mw2.o(th, "MyLocationOverlay", "moveMapToLocation");
                th.printStackTrace();
            }
        }
    }

    public final void l() {
        MyLocationStyle myLocationStyle = this.d;
        if (myLocationStyle == null) {
            MyLocationStyle myLocationStyle2 = new MyLocationStyle();
            this.d = myLocationStyle2;
            myLocationStyle2.j(sd.c("location_map_gps_locked.png"));
        } else if (myLocationStyle.e() == null || this.d.e().c() == null) {
            this.d.j(sd.c("location_map_gps_locked.png"));
        }
        n();
    }

    public final void m() {
        ds dsVar = this.c;
        if (dsVar != null) {
            try {
                this.a.w(dsVar.b());
            } catch (Throwable th) {
                mw2.o(th, "MyLocationOverlay", "locationIconRemove");
                th.printStackTrace();
            }
            this.c = null;
        }
        q81 q81Var = this.b;
        if (q81Var != null) {
            q81Var.g();
            this.b.a();
            this.b = null;
            bt2 bt2Var = this.h;
            if (bt2Var != null) {
                bt2Var.b(null);
            }
        }
    }

    public final void n() {
        try {
            if (this.c == null) {
                this.c = this.a.A(new CircleOptions().o(1.0f));
            }
            ds dsVar = this.c;
            if (dsVar != null) {
                if (dsVar.d() != this.d.h()) {
                    this.c.j(this.d.h());
                }
                if (this.c.a() != this.d.f()) {
                    this.c.g(this.d.f());
                }
                if (this.c.c() != this.d.g()) {
                    this.c.i(this.d.g());
                }
                LatLng latLng = this.e;
                if (latLng != null) {
                    this.c.f(latLng);
                }
                this.c.h(this.f);
                this.c.k(true);
            }
            if (this.b == null) {
                this.b = this.a.f(new MarkerOptions().w(false));
            }
            q81 q81Var = this.b;
            if (q81Var != null) {
                q81Var.h(this.d.c(), this.d.d());
                if (this.b.b() == null || this.b.b().size() == 0) {
                    this.b.i(this.d.e());
                } else if (this.d.e() != null && !((BitmapDescriptor) this.b.b().get(0)).equals(this.d.e())) {
                    this.b.i(this.d.e());
                }
                LatLng latLng2 = this.e;
                if (latLng2 != null) {
                    this.b.k(latLng2);
                    this.b.o(true);
                }
            }
            k();
            bt2 bt2Var = this.h;
            if (bt2Var != null) {
                bt2Var.b(this.b);
            }
        } catch (Throwable th) {
            mw2.o(th, "MyLocationOverlay", "myLocStyle");
            th.printStackTrace();
        }
    }
}
