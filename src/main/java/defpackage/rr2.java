package defpackage;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.RemoteException;
import com.amap.api.maps2d.model.CircleOptions;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class rr2 {
    public static int f;
    public tr2 a;
    public CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public b c = new b(this, 0);
    public Handler d = new Handler();
    public Runnable e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final synchronized void run() {
            try {
                Object[] array = rr2.this.b.toArray();
                Arrays.sort(array, rr2.this.c);
                rr2.this.b.clear();
                for (Object obj : array) {
                    rr2.this.b.add((xr2) obj);
                }
            } catch (Throwable th) {
                mw2.o(th, "MapOverlayImageView", "changeOverlayIndex");
            }
        }
    }

    public class b implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            xr2 xr2Var = (xr2) obj;
            xr2 xr2Var2 = (xr2) obj2;
            if (xr2Var == null || xr2Var2 == null) {
                return 0;
            }
            try {
                if (xr2Var.e() > xr2Var2.e()) {
                    return 1;
                }
                return xr2Var.e() < xr2Var2.e() ? -1 : 0;
            } catch (Exception e) {
                ut2.j(e, "GLOverlayLayer", "compare");
                return 0;
            }
        }

        public /* synthetic */ b(rr2 rr2Var, byte b) {
            this();
        }
    }

    public rr2(tr2 tr2Var) {
        this.a = tr2Var;
    }

    public static synchronized String b(String str) {
        f++;
        return str + f;
    }

    public final synchronized ur2 a(CircleOptions circleOptions) {
        if (circleOptions == null) {
            return null;
        }
        x33 x33Var = new x33(this.a);
        x33Var.k(circleOptions.e());
        x33Var.i(circleOptions.d());
        x33Var.setVisible(circleOptions.j());
        x33Var.l(circleOptions.h());
        x33Var.p(circleOptions.i());
        x33Var.g(circleOptions.g());
        x33Var.j(circleOptions.f());
        e(x33Var);
        return x33Var;
    }

    public final void d() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((xr2) it.next()).destroy();
        }
        try {
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                ((xr2) it2.next()).destroy();
            }
            this.b.clear();
        } catch (Exception e) {
            ut2.j(e, "GLOverlayLayer", "clear");
            new StringBuilder("GLOverlayLayer clear erro").append(e.getMessage());
        }
    }

    public final void e(xr2 xr2Var) {
        try {
            i(xr2Var.getId());
            this.b.add(xr2Var);
            k();
        } catch (Throwable th) {
            ut2.j(th, "GLOverlayLayer", "addOverlay");
        }
    }

    public final void f(Canvas canvas) {
        Object[] array = this.b.toArray();
        Arrays.sort(array, this.c);
        this.b.clear();
        for (Object obj : array) {
            try {
                this.b.add((xr2) obj);
            } catch (Throwable th) {
                ut2.j(th, "GLOverlayLayer", "draw");
            }
        }
        int size = this.b.size();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            xr2 xr2Var = (xr2) it.next();
            try {
                if (xr2Var.isVisible()) {
                    if (size <= 20) {
                        xr2Var.c(canvas);
                    } else if (xr2Var.a()) {
                        xr2Var.c(canvas);
                    }
                }
            } catch (RemoteException e) {
                ut2.j(e, "GLOverlayLayer", "draw");
            }
        }
    }

    public final void h() {
        try {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((xr2) it.next()).destroy();
            }
            d();
        } catch (Exception e) {
            ut2.j(e, "GLOverlayLayer", "destory");
            new StringBuilder("GLOverlayLayer destory erro").append(e.getMessage());
        }
    }

    public final boolean i(String str) {
        try {
            xr2 xr2VarJ = j(str);
            if (xr2VarJ != null) {
                return this.b.remove(xr2VarJ);
            }
            return false;
        } catch (Throwable th) {
            ut2.j(th, "GLOverlayLayer", "removeOverlay");
            return false;
        }
    }

    public final xr2 j(String str) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            xr2 xr2Var = (xr2) it.next();
            if (xr2Var != null && xr2Var.getId().equals(str)) {
                return xr2Var;
            }
        }
        return null;
    }

    public final void k() {
        this.d.removeCallbacks(this.e);
        this.d.postDelayed(this.e, 10L);
    }
}
