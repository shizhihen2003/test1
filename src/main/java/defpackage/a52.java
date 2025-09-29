package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class a52 implements RecyclerView.t {
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public float g;
    public float h;
    public int i;
    public int j;
    public c k;
    public RecyclerView l;
    public OverScroller m;
    public int o;
    public int p;
    public int q;
    public int r;
    public int y;
    public final Runnable n = new a();
    public int s = 16;
    public int t = (int) (Resources.getSystem().getDisplayMetrics().density * 56.0f);
    public int u = 0;
    public int v = 0;
    public boolean w = true;
    public boolean x = true;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a52.this.m == null || !a52.this.m.computeScrollOffset()) {
                return;
            }
            a52 a52Var = a52.this;
            a52Var.o(a52Var.f);
            tl2.j0(a52.this.l, a52.this.n);
        }
    }

    public interface b extends c {
        void a(int i);

        void c(int i);
    }

    public interface c {
        void b(int i, int i2, boolean z);
    }

    public a52() {
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.a) {
            n();
            return;
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                if (!this.d && !this.e) {
                    j(recyclerView, motionEvent);
                }
                m(motionEvent);
                return;
            }
            if (action != 3 && action != 6) {
                return;
            }
        }
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (!this.a || recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 5) {
            n();
        }
        this.l = recyclerView;
        int height = recyclerView.getHeight();
        int i = this.u;
        this.o = i;
        int i2 = this.t;
        this.p = i + i2;
        int i3 = this.v;
        this.q = (height + i3) - i2;
        this.r = height + i3;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void e(boolean z) {
    }

    public final void i(RecyclerView recyclerView, float f, float f2) {
        int childAdapterPosition;
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(f, f2);
        if (viewFindChildViewUnder == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder) - this.y) == -1 || this.c == childAdapterPosition) {
            return;
        }
        this.c = childAdapterPosition;
        l();
    }

    public final void j(RecyclerView recyclerView, MotionEvent motionEvent) {
        i(recyclerView, motionEvent.getX(), motionEvent.getY());
    }

    public final void k(Context context) {
        if (this.m == null) {
            this.m = new OverScroller(context, new LinearInterpolator());
        }
    }

    public final void l() {
        int i;
        int i2;
        if (this.k == null || (i = this.b) == -1 || (i2 = this.c) == -1) {
            return;
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(this.b, this.c);
        if (iMin < 0) {
            return;
        }
        int i3 = this.i;
        if (i3 != -1 && this.j != -1) {
            if (iMin > i3) {
                this.k.b(i3, iMin - 1, false);
            } else if (iMin < i3) {
                this.k.b(iMin, i3 - 1, true);
            }
            int i4 = this.j;
            if (iMax > i4) {
                this.k.b(i4 + 1, iMax, true);
            } else if (iMax < i4) {
                this.k.b(iMax + 1, i4, false);
            }
        } else if (iMax - iMin == 1) {
            this.k.b(iMin, iMin, true);
        } else {
            this.k.b(iMin, iMax, true);
        }
        this.i = iMin;
        this.j = iMax;
    }

    public final void m(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int i = this.o;
        if (y >= i && y <= this.p) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            int i2 = this.p;
            int i3 = this.o;
            this.f = (int) (this.s * (((i2 - i3) - (y - i3)) / (i2 - i3)) * (-1.0f));
            if (this.d) {
                return;
            }
            this.d = true;
            r();
            return;
        }
        if (this.w && y < i) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            this.f = this.s * (-1);
            if (this.d) {
                return;
            }
            this.d = true;
            r();
            return;
        }
        if (y >= this.q && y <= this.r) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            float f = y;
            int i4 = this.q;
            this.f = (int) (this.s * ((f - i4) / (this.r - i4)));
            if (this.e) {
                return;
            }
            this.e = true;
            r();
            return;
        }
        if (!this.x || y <= this.r) {
            this.e = false;
            this.d = false;
            this.g = Float.MIN_VALUE;
            this.h = Float.MIN_VALUE;
            t();
            return;
        }
        this.g = motionEvent.getX();
        this.h = motionEvent.getY();
        this.f = this.s;
        if (this.d) {
            return;
        }
        this.d = true;
        r();
    }

    public final void n() {
        p(false);
        c cVar = this.k;
        if (cVar != null && (cVar instanceof b)) {
            ((b) cVar).c(this.c);
        }
        this.b = -1;
        this.c = -1;
        this.i = -1;
        this.j = -1;
        this.d = false;
        this.e = false;
        this.g = Float.MIN_VALUE;
        this.h = Float.MIN_VALUE;
        t();
    }

    public final void o(int i) {
        this.l.scrollBy(0, i > 0 ? Math.min(i, this.s) : Math.max(i, -this.s));
        float f = this.g;
        if (f != Float.MIN_VALUE) {
            float f2 = this.h;
            if (f2 != Float.MIN_VALUE) {
                i(this.l, f, f2);
            }
        }
    }

    public void p(boolean z) {
        this.a = z;
    }

    public a52 q(int i) {
        this.y = i;
        return this;
    }

    public void r() {
        RecyclerView recyclerView = this.l;
        if (recyclerView == null) {
            return;
        }
        k(recyclerView.getContext());
        if (this.m.isFinished()) {
            this.l.removeCallbacks(this.n);
            OverScroller overScroller = this.m;
            overScroller.startScroll(0, overScroller.getCurrY(), 0, 5000, 100000);
            tl2.j0(this.l, this.n);
        }
    }

    public void s(int i) {
        p(true);
        this.b = i;
        this.c = i;
        this.i = i;
        this.j = i;
        c cVar = this.k;
        if (cVar == null || !(cVar instanceof b)) {
            return;
        }
        ((b) cVar).a(i);
    }

    public void t() {
        try {
            OverScroller overScroller = this.m;
            if (overScroller == null || overScroller.isFinished()) {
                return;
            }
            this.l.removeCallbacks(this.n);
            this.m.abortAnimation();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public a52 u(c cVar) {
        this.k = cVar;
        return this;
    }
}
