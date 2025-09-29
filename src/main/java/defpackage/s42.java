package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.b;
import com.bumptech.glide.c;
import defpackage.b90;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class s42 implements vw1, x42, tx1 {
    public static final boolean E = Log.isLoggable("GlideRequest", 2);
    public int A;
    public int B;
    public boolean C;
    public RuntimeException D;
    public int a;
    public final String b;
    public final w62 c;
    public final Object d;
    public final ax1 e;
    public final xw1 f;
    public final Context g;
    public final c h;
    public final Object i;
    public final Class j;
    public final xc k;
    public final int l;
    public final int m;
    public final po1 n;
    public final rb2 o;
    public final List p;
    public final fg2 q;
    public final Executor r;
    public px1 s;
    public b90.d t;
    public long u;
    public volatile b90 v;
    public a w;
    public Drawable x;
    public Drawable y;
    public Drawable z;

    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public s42(Context context, c cVar, Object obj, Object obj2, Class cls, xc xcVar, int i, int i2, po1 po1Var, rb2 rb2Var, ax1 ax1Var, List list, xw1 xw1Var, b90 b90Var, fg2 fg2Var, Executor executor) {
        this.b = E ? String.valueOf(super.hashCode()) : null;
        this.c = w62.a();
        this.d = obj;
        this.g = context;
        this.h = cVar;
        this.i = obj2;
        this.j = cls;
        this.k = xcVar;
        this.l = i;
        this.m = i2;
        this.n = po1Var;
        this.o = rb2Var;
        this.e = ax1Var;
        this.p = list;
        this.f = xw1Var;
        this.v = b90Var;
        this.q = fg2Var;
        this.r = executor;
        this.w = a.PENDING;
        if (this.D == null && cVar.g().a(b.d.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    public static int w(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    public static s42 z(Context context, c cVar, Object obj, Object obj2, Class cls, xc xcVar, int i, int i2, po1 po1Var, rb2 rb2Var, ax1 ax1Var, List list, xw1 xw1Var, b90 b90Var, fg2 fg2Var, Executor executor) {
        return new s42(context, cVar, obj, obj2, cls, xcVar, i, i2, po1Var, rb2Var, ax1Var, list, xw1Var, b90Var, fg2Var, executor);
    }

    public final void A(rj0 rj0Var, int i) {
        boolean zC;
        this.c.c();
        synchronized (this.d) {
            try {
                rj0Var.k(this.D);
                int iH = this.h.h();
                if (iH <= i) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Load failed for ");
                    sb.append(this.i);
                    sb.append(" with size [");
                    sb.append(this.A);
                    sb.append("x");
                    sb.append(this.B);
                    sb.append("]");
                    if (iH <= 4) {
                        rj0Var.g("Glide");
                    }
                }
                this.t = null;
                this.w = a.FAILED;
                boolean z = true;
                this.C = true;
                try {
                    List list = this.p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zC = false;
                        while (it.hasNext()) {
                            zC |= ((ax1) it.next()).c(rj0Var, this.i, this.o, t());
                        }
                    } else {
                        zC = false;
                    }
                    ax1 ax1Var = this.e;
                    if (ax1Var == null || !ax1Var.c(rj0Var, this.i, this.o, t())) {
                        z = false;
                    }
                    if (!(zC | z)) {
                        C();
                    }
                    this.C = false;
                    x();
                    vj0.f("GlideRequest", this.a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void B(px1 px1Var, Object obj, mz mzVar, boolean z) {
        boolean zG;
        boolean zT = t();
        this.w = a.COMPLETE;
        this.s = px1Var;
        if (this.h.h() <= 3) {
            StringBuilder sb = new StringBuilder();
            sb.append("Finished loading ");
            sb.append(obj.getClass().getSimpleName());
            sb.append(" from ");
            sb.append(mzVar);
            sb.append(" for ");
            sb.append(this.i);
            sb.append(" with size [");
            sb.append(this.A);
            sb.append("x");
            sb.append(this.B);
            sb.append("] in ");
            sb.append(v31.a(this.u));
            sb.append(" ms");
        }
        boolean z2 = true;
        this.C = true;
        try {
            List list = this.p;
            if (list != null) {
                Iterator it = list.iterator();
                zG = false;
                while (it.hasNext()) {
                    zG |= ((ax1) it.next()).g(obj, this.i, this.o, mzVar, zT);
                }
            } else {
                zG = false;
            }
            ax1 ax1Var = this.e;
            if (ax1Var == null || !ax1Var.g(obj, this.i, this.o, mzVar, zT)) {
                z2 = false;
            }
            if (!(z2 | zG)) {
                this.o.d(obj, this.q.a(mzVar, zT));
            }
            this.C = false;
            y();
            vj0.f("GlideRequest", this.a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    public final void C() {
        if (m()) {
            Drawable drawableR = this.i == null ? r() : null;
            if (drawableR == null) {
                drawableR = q();
            }
            if (drawableR == null) {
                drawableR = s();
            }
            this.o.h(drawableR);
        }
    }

    @Override // defpackage.vw1
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.tx1
    public void b(rj0 rj0Var) {
        A(rj0Var, 5);
    }

    @Override // defpackage.tx1
    public void c(px1 px1Var, mz mzVar, boolean z) {
        this.c.c();
        px1 px1Var2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (px1Var == null) {
                        b(new rj0("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = px1Var.get();
                    try {
                        if (obj != null && this.j.isAssignableFrom(obj.getClass())) {
                            if (n()) {
                                B(px1Var, obj, mzVar, z);
                                return;
                            }
                            this.s = null;
                            this.w = a.COMPLETE;
                            vj0.f("GlideRequest", this.a);
                            this.v.k(px1Var);
                            return;
                        }
                        this.s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(px1Var);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        b(new rj0(sb.toString()));
                        this.v.k(px1Var);
                    } catch (Throwable th) {
                        px1Var2 = px1Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (px1Var2 != null) {
                this.v.k(px1Var2);
            }
            throw th3;
        }
    }

    @Override // defpackage.vw1
    public void clear() {
        synchronized (this.d) {
            try {
                h();
                this.c.c();
                a aVar = this.w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                px1 px1Var = this.s;
                if (px1Var != null) {
                    this.s = null;
                } else {
                    px1Var = null;
                }
                if (l()) {
                    this.o.l(s());
                }
                vj0.f("GlideRequest", this.a);
                this.w = aVar2;
                if (px1Var != null) {
                    this.v.k(px1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw1
    public boolean d(vw1 vw1Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        xc xcVar;
        po1 po1Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        xc xcVar2;
        po1 po1Var2;
        int size2;
        if (!(vw1Var instanceof s42)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.l;
                i2 = this.m;
                obj = this.i;
                cls = this.j;
                xcVar = this.k;
                po1Var = this.n;
                List list = this.p;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        s42 s42Var = (s42) vw1Var;
        synchronized (s42Var.d) {
            try {
                i3 = s42Var.l;
                i4 = s42Var.m;
                obj2 = s42Var.i;
                cls2 = s42Var.j;
                xcVar2 = s42Var.k;
                po1Var2 = s42Var.n;
                List list2 = s42Var.p;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i == i3 && i2 == i4 && ck2.c(obj, obj2) && cls.equals(cls2) && xcVar.equals(xcVar2) && po1Var == po1Var2 && size == size2;
    }

    @Override // defpackage.vw1
    public void e() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x42
    public void f(int i, int i2) throws Throwable {
        Object obj;
        this.c.c();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = E;
                    if (z) {
                        v("Got onSizeReady in " + v31.a(this.u));
                    }
                    if (this.w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        this.w = aVar;
                        float fV = this.k.v();
                        this.A = w(i, fV);
                        this.B = w(i2, fV);
                        if (z) {
                            v("finished setup for calling load in " + v31.a(this.u));
                        }
                        obj = obj2;
                        try {
                            this.t = this.v.f(this.h, this.i, this.k.u(), this.A, this.B, this.k.t(), this.j, this.n, this.k.h(), this.k.x(), this.k.H(), this.k.D(), this.k.n(), this.k.B(), this.k.z(), this.k.y(), this.k.m(), this, this.r);
                            if (this.w != aVar) {
                                this.t = null;
                            }
                            if (z) {
                                v("finished onSizeReady in " + v31.a(this.u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // defpackage.tx1
    public Object g() {
        this.c.c();
        return this.d;
    }

    public final void h() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // defpackage.vw1
    public boolean i() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.CLEARED;
        }
        return z;
    }

    @Override // defpackage.vw1
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            try {
                a aVar = this.w;
                z = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z;
    }

    @Override // defpackage.vw1
    public void j() {
        synchronized (this.d) {
            try {
                h();
                this.c.c();
                this.u = v31.b();
                Object obj = this.i;
                if (obj == null) {
                    if (ck2.u(this.l, this.m)) {
                        this.A = this.l;
                        this.B = this.m;
                    }
                    A(new rj0("Received null model"), r() == null ? 5 : 3);
                    return;
                }
                a aVar = this.w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    c(this.s, mz.MEMORY_CACHE, false);
                    return;
                }
                p(obj);
                this.a = vj0.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.w = aVar3;
                if (ck2.u(this.l, this.m)) {
                    f(this.l, this.m);
                } else {
                    this.o.b(this);
                }
                a aVar4 = this.w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && m()) {
                    this.o.j(s());
                }
                if (E) {
                    v("finished run method in " + v31.a(this.u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw1
    public boolean k() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    public final boolean l() {
        xw1 xw1Var = this.f;
        return xw1Var == null || xw1Var.f(this);
    }

    public final boolean m() {
        xw1 xw1Var = this.f;
        return xw1Var == null || xw1Var.g(this);
    }

    public final boolean n() {
        xw1 xw1Var = this.f;
        return xw1Var == null || xw1Var.h(this);
    }

    public final void o() {
        h();
        this.c.c();
        this.o.f(this);
        b90.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    public final void p(Object obj) {
        List<ax1> list = this.p;
        if (list == null) {
            return;
        }
        for (ax1 ax1Var : list) {
        }
    }

    public final Drawable q() {
        if (this.x == null) {
            Drawable drawableJ = this.k.j();
            this.x = drawableJ;
            if (drawableJ == null && this.k.i() > 0) {
                this.x = u(this.k.i());
            }
        }
        return this.x;
    }

    public final Drawable r() {
        if (this.z == null) {
            Drawable drawableK = this.k.k();
            this.z = drawableK;
            if (drawableK == null && this.k.l() > 0) {
                this.z = u(this.k.l());
            }
        }
        return this.z;
    }

    public final Drawable s() {
        if (this.y == null) {
            Drawable drawableQ = this.k.q();
            this.y = drawableQ;
            if (drawableQ == null && this.k.r() > 0) {
                this.y = u(this.k.r());
            }
        }
        return this.y;
    }

    public final boolean t() {
        xw1 xw1Var = this.f;
        return xw1Var == null || !xw1Var.getRoot().a();
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    public final Drawable u(int i) {
        return j60.a(this.h, i, this.k.w() != null ? this.k.w() : this.g.getTheme());
    }

    public final void v(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" this: ");
        sb.append(this.b);
    }

    public final void x() {
        xw1 xw1Var = this.f;
        if (xw1Var != null) {
            xw1Var.b(this);
        }
    }

    public final void y() {
        xw1 xw1Var = this.f;
        if (xw1Var != null) {
            xw1Var.c(this);
        }
    }
}
