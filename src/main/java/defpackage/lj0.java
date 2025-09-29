package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class lj0 {
    public final ej0 a;
    public final Handler b;
    public final List c;
    public final bx1 d;
    public final ee e;
    public boolean f;
    public boolean g;
    public boolean h;
    public ww1 i;
    public a j;
    public boolean k;
    public a l;
    public Bitmap m;
    public ag2 n;
    public a o;
    public int p;
    public int q;
    public int r;

    public static class a extends bz {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap g;

        public a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        public Bitmap c() {
            return this.g;
        }

        @Override // defpackage.rb2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(Bitmap bitmap, eg2 eg2Var) {
            this.g = bitmap;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }

        @Override // defpackage.rb2
        public void l(Drawable drawable) {
            this.g = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                lj0.this.m((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            lj0.this.d.n((a) message.obj);
            return false;
        }
    }

    public interface d {
    }

    public lj0(com.bumptech.glide.a aVar, ej0 ej0Var, int i, int i2, ag2 ag2Var, Bitmap bitmap) {
        this(aVar.f(), com.bumptech.glide.a.t(aVar.h()), ej0Var, null, i(com.bumptech.glide.a.t(aVar.h()), i, i2), ag2Var, bitmap);
    }

    public static oz0 g() {
        return new wf1(Double.valueOf(Math.random()));
    }

    public static ww1 i(bx1 bx1Var, int i, int i2) {
        return bx1Var.g().a(((gx1) ((gx1) gx1.g0(e40.b).e0(true)).Y(true)).Q(i, i2));
    }

    public void a() {
        this.c.clear();
        n();
        q();
        a aVar = this.j;
        if (aVar != null) {
            this.d.n(aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.d.n(aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.d.n(aVar3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    public Bitmap c() {
        a aVar = this.j;
        return aVar != null ? aVar.c() : this.m;
    }

    public int d() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.e;
        }
        return -1;
    }

    public Bitmap e() {
        return this.m;
    }

    public int f() {
        return this.a.c();
    }

    public int h() {
        return this.r;
    }

    public int j() {
        return this.a.h() + this.p;
    }

    public int k() {
        return this.q;
    }

    public final void l() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            qn1.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.f();
            this.h = false;
        }
        a aVar = this.o;
        if (aVar != null) {
            this.o = null;
            m(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.a.d();
        this.a.b();
        this.l = new a(this.b, this.a.g(), jUptimeMillis);
        this.i.a(gx1.h0(g())).t0(this.a).n0(this.l);
    }

    public void m(a aVar) {
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.o = aVar;
                return;
            }
        }
        if (aVar.c() != null) {
            n();
            a aVar2 = this.j;
            this.j = aVar;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                ((b) this.c.get(size)).a();
            }
            if (aVar2 != null) {
                this.b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    public final void n() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.c(bitmap);
            this.m = null;
        }
    }

    public void o(ag2 ag2Var, Bitmap bitmap) {
        this.n = (ag2) qn1.d(ag2Var);
        this.m = (Bitmap) qn1.d(bitmap);
        this.i = this.i.a(new gx1().a0(ag2Var));
        this.p = ck2.h(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    public final void p() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        l();
    }

    public final void q() {
        this.f = false;
    }

    public void r(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    public void s(b bVar) {
        this.c.remove(bVar);
        if (this.c.isEmpty()) {
            q();
        }
    }

    public void setOnEveryFrameReadyListener(d dVar) {
    }

    public lj0(ee eeVar, bx1 bx1Var, ej0 ej0Var, Handler handler, ww1 ww1Var, ag2 ag2Var, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = bx1Var;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = eeVar;
        this.b = handler;
        this.i = ww1Var;
        this.a = ej0Var;
        o(ag2Var, bitmap);
    }
}
