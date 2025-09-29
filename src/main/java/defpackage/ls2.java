package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps2d.model.LatLng;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class ls2 extends View {
    public m03 a;
    public ArrayList b;
    public ArrayList c;
    public volatile int d;
    public c e;
    public Handler f;
    public Runnable g;
    public yr2 i;
    public vr2 j;
    public vr2 m;
    public float n;
    public CopyOnWriteArrayList p;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final synchronized void run() {
            try {
                Collections.sort(ls2.this.c, ls2.this.e);
                Collections.sort(ls2.this.b, ls2.this.e);
                ls2.this.postInvalidate();
            } catch (Throwable th) {
                mw2.o(th, "MapOverlayImageView", "changeOverlayIndex");
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ls2 ls2Var = ls2.this;
                ls2Var.a.W(ls2Var.q());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static class c implements Serializable, Comparator {
        public static int a(wr2 wr2Var, wr2 wr2Var2) {
            if (wr2Var == null || wr2Var2 == null) {
                return 0;
            }
            try {
                if (wr2Var.e() > wr2Var2.e()) {
                    return 1;
                }
                return wr2Var.e() < wr2Var2.e() ? -1 : 0;
            } catch (Throwable th) {
                ut2.j(th, "MapOverlayImageView", "compare");
                return 0;
            }
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return a((wr2) obj, (wr2) obj2);
        }
    }

    public ls2(Context context, m03 m03Var) {
        super(context, null);
        this.b = new ArrayList(8);
        this.c = new ArrayList(8);
        this.d = 0;
        this.e = new c();
        this.f = new Handler();
        this.g = new a();
        this.m = null;
        this.n = 0.0f;
        this.p = new CopyOnWriteArrayList();
        this.a = m03Var;
    }

    public static boolean g(Rect rect, int i, int i2) {
        return rect.contains(i, i2);
    }

    public final synchronized vr2 a(MotionEvent motionEvent) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            vr2 vr2Var = (vr2) this.c.get(size);
            if (vr2Var != null && g(vr2Var.a(), (int) motionEvent.getX(), (int) motionEvent.getY())) {
                return vr2Var;
            }
        }
        return null;
    }

    public final bs2 b(Iterator it, Rect rect, yr2 yr2Var) {
        if (!it.hasNext()) {
            return null;
        }
        df2.a(it.next());
        throw null;
    }

    public final m03 d() {
        return this.a;
    }

    public final synchronized void e(vr2 vr2Var) {
        try {
            r(vr2Var);
            vr2Var.t(u());
            this.c.remove(vr2Var);
            this.c.add(vr2Var);
            Collections.sort(this.c, this.e);
        } catch (Throwable th) {
            ut2.j(th, "MapOverlayImageView", "addMarker");
        }
    }

    public final synchronized void f(Canvas canvas) {
        v();
        Rect rect = new Rect(0, 0, this.a.y0(), this.a.x0());
        yr2 yr2Var = new yr2();
        Iterator it = this.c.iterator();
        Iterator it2 = this.b.iterator();
        vr2 vr2VarI = i(it, rect, yr2Var);
        b(it2, rect, yr2Var);
        while (vr2VarI != null) {
            vr2VarI.getClass();
            vr2VarI.c(canvas);
            vr2VarI = i(it, rect, yr2Var);
        }
    }

    public final int h() {
        return this.c.size();
    }

    public final vr2 i(Iterator it, Rect rect, yr2 yr2Var) {
        while (it.hasNext()) {
            vr2 vr2Var = (vr2) it.next();
            LatLng latLngO = vr2Var.o();
            if (latLngO != null) {
                this.a.c(latLngO.a, latLngO.b, yr2Var);
                if (g(rect, yr2Var.a, yr2Var.b)) {
                    return vr2Var;
                }
            }
        }
        return null;
    }

    public final synchronized boolean k(vr2 vr2Var) {
        boolean zRemove;
        r(vr2Var);
        zRemove = this.c.remove(vr2Var);
        postInvalidate();
        this.a.postInvalidate();
        return zRemove;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r5.i = new defpackage.yr2(r2.left + (r1.getWidth() / 2), r2.top);
        r5.j = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean l(android.view.MotionEvent r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.ArrayList r0 = r5.c     // Catch: java.lang.Throwable -> L3e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L3e
            int r0 = r0 + (-1)
        L9:
            if (r0 < 0) goto L43
            java.util.ArrayList r1 = r5.c     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L3e
            vr2 r1 = (defpackage.vr2) r1     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L40
            android.graphics.Rect r2 = r1.a()     // Catch: java.lang.Throwable -> L3e
            float r3 = r6.getX()     // Catch: java.lang.Throwable -> L3e
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L3e
            float r4 = r6.getY()     // Catch: java.lang.Throwable -> L3e
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L3e
            boolean r3 = g(r2, r3, r4)     // Catch: java.lang.Throwable -> L3e
            if (r3 == 0) goto L40
            yr2 r6 = new yr2     // Catch: java.lang.Throwable -> L3e
            int r0 = r2.left     // Catch: java.lang.Throwable -> L3e
            int r4 = r1.getWidth()     // Catch: java.lang.Throwable -> L3e
            int r4 = r4 / 2
            int r0 = r0 + r4
            int r2 = r2.top     // Catch: java.lang.Throwable -> L3e
            r6.<init>(r0, r2)     // Catch: java.lang.Throwable -> L3e
            r5.i = r6     // Catch: java.lang.Throwable -> L3e
            r5.j = r1     // Catch: java.lang.Throwable -> L3e
            goto L44
        L3e:
            r6 = move-exception
            goto L46
        L40:
            int r0 = r0 + (-1)
            goto L9
        L43:
            r3 = 0
        L44:
            monitor-exit(r5)
            return r3
        L46:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls2.l(android.view.MotionEvent):boolean");
    }

    public final synchronized void m() {
        try {
            ArrayList arrayList = this.c;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((vr2) it.next()).destroy();
                }
                this.c.clear();
            }
            ArrayList arrayList2 = this.b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            this.a.postInvalidate();
        } catch (Throwable th) {
            ut2.j(th, "MapOverlayImageView", "clear");
        }
    }

    public final synchronized void n(vr2 vr2Var) {
        if (vr2Var != null) {
            try {
                vr2 vr2Var2 = this.m;
                if (vr2Var2 != vr2Var) {
                    if (vr2Var2 != null && vr2Var2.e() == 2.14748365E9f) {
                        this.m.s(this.n);
                    }
                    this.n = vr2Var.e();
                    this.m = vr2Var;
                    vr2Var.s(2.14748365E9f);
                    o();
                }
            } finally {
            }
        }
    }

    public final void o() {
        this.f.removeCallbacks(this.g);
        this.f.postDelayed(this.g, 5L);
    }

    public final void p(vr2 vr2Var) {
        if (this.i == null) {
            this.i = new yr2();
        }
        Rect rectA = vr2Var.a();
        this.i = new yr2(rectA.left + (vr2Var.getWidth() / 2), rectA.top);
        this.j = vr2Var;
        try {
            this.a.o().post(new b());
        } catch (Throwable th) {
            ut2.j(th, "MapOverlayImageView", "showInfoWindow");
        }
    }

    public final vr2 q() {
        return this.j;
    }

    public final void r(vr2 vr2Var) {
        if (t(vr2Var)) {
            this.a.m0();
        }
    }

    public final void s() {
        try {
            Handler handler = this.f;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            m();
        } catch (Exception e) {
            ut2.j(e, "MapOverlayImageView", "destory");
            new StringBuilder("MapOverlayImageView clear erro").append(e.getMessage());
        }
    }

    public final boolean t(vr2 vr2Var) {
        return this.a.j0(vr2Var);
    }

    public final int u() {
        int i = this.d;
        this.d = i + 1;
        return i;
    }

    public final void v() {
        vr2 vr2Var;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vr2 vr2Var2 = (vr2) it.next();
            if (vr2Var2 != null && (vr2Var = this.j) != null && vr2Var.getId().equals(vr2Var2.getId())) {
                try {
                    if (this.j.k()) {
                        return;
                    }
                } catch (RemoteException e) {
                    ut2.j(e, "MapOverlayImageView", "redrawInfoWindow");
                }
                Rect rectA = vr2Var2.a();
                this.i = new yr2(rectA.left + (vr2Var2.getWidth() / 2), rectA.top);
                this.a.O0();
            }
        }
    }
}
