package defpackage;

import android.util.Log;
import android.util.Size;
import com.google.common.util.concurrent.ListenableFuture;
import com.hyphenate.util.HanziToPinyin;
import defpackage.nh;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class r10 {
    public static final Size i = new Size(0, 0);
    public static final boolean j = b41.f("DeferrableSurface");
    public static final AtomicInteger k = new AtomicInteger(0);
    public static final AtomicInteger l = new AtomicInteger(0);
    public final Object a;
    public int b;
    public boolean c;
    public nh.a d;
    public final ListenableFuture e;
    public final Size f;
    public final int g;
    public Class h;

    public static final class a extends Exception {
        public r10 a;

        public a(String str, r10 r10Var) {
            super(str);
            this.a = r10Var;
        }

        public r10 a() {
            return this.a;
        }
    }

    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public r10() {
        this(i, 0);
    }

    public void c() {
        nh.a aVar;
        synchronized (this.a) {
            try {
                if (this.c) {
                    aVar = null;
                } else {
                    this.c = true;
                    if (this.b == 0) {
                        aVar = this.d;
                        this.d = null;
                    } else {
                        aVar = null;
                    }
                    if (b41.f("DeferrableSurface")) {
                        b41.a("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void d() {
        nh.a aVar;
        synchronized (this.a) {
            try {
                int i2 = this.b;
                if (i2 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i3 = i2 - 1;
                this.b = i3;
                if (i3 == 0 && this.c) {
                    aVar = this.d;
                    this.d = null;
                } else {
                    aVar = null;
                }
                if (b41.f("DeferrableSurface")) {
                    b41.a("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.c + HanziToPinyin.Token.SEPARATOR + this);
                    if (this.b == 0) {
                        m("Surface no longer in use", l.get(), k.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public Class e() {
        return this.h;
    }

    public Size f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public final ListenableFuture h() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return ri0.f(new a("DeferrableSurface already closed.", this));
                }
                return n();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ListenableFuture i() {
        return ri0.j(this.e);
    }

    public void j() {
        synchronized (this.a) {
            try {
                int i2 = this.b;
                if (i2 == 0 && this.c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.b = i2 + 1;
                if (b41.f("DeferrableSurface")) {
                    if (this.b == 1) {
                        m("New surface in use", l.get(), k.incrementAndGet());
                    }
                    b41.a("DeferrableSurface", "use count+1, useCount=" + this.b + HanziToPinyin.Token.SEPARATOR + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ Object k(nh.a aVar) {
        synchronized (this.a) {
            this.d = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    public final /* synthetic */ void l(String str) throws ExecutionException, InterruptedException {
        try {
            this.e.get();
            m("Surface terminated", l.decrementAndGet(), k.get());
        } catch (Exception e) {
            b41.c("DeferrableSurface", "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", this, Boolean.valueOf(this.c), Integer.valueOf(this.b)), e);
            }
        }
    }

    public final void m(String str, int i2, int i3) {
        if (!j && b41.f("DeferrableSurface")) {
            b41.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        b41.a("DeferrableSurface", str + "[total_surfaces=" + i2 + ", used_surfaces=" + i3 + "](" + this + "}");
    }

    public abstract ListenableFuture n();

    public void o(Class cls) {
        this.h = cls;
    }

    public r10(Size size, int i2) {
        this.a = new Object();
        this.b = 0;
        this.c = false;
        this.f = size;
        this.g = i2;
        ListenableFuture listenableFutureA = nh.a(new nh.c() { // from class: p10
            @Override // nh.c
            public final Object a(nh.a aVar) {
                return this.a.k(aVar);
            }
        });
        this.e = listenableFutureA;
        if (b41.f("DeferrableSurface")) {
            m("Surface created", l.incrementAndGet(), k.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            listenableFutureA.addListener(new Runnable() { // from class: q10
                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    this.a.l(stackTraceString);
                }
            }, go.a());
        }
    }
}
