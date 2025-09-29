package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zm2 extends zc {
    public static boolean f;
    public static int g = R$id.glide_custom_view_target_tag;
    public final View a;
    public final a b;
    public View.OnAttachStateChangeListener c;
    public boolean d;
    public boolean e;

    public static final class a {
        public static Integer e;
        public final View a;
        public final List b = new ArrayList();
        public boolean c;
        public ViewTreeObserverOnPreDrawListenerC0122a d;

        /* renamed from: zm2$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0122a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference a;

            public ViewTreeObserverOnPreDrawListenerC0122a(a aVar) {
                this.a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("OnGlobalLayoutListener called attachStateListener=");
                    sb.append(this);
                }
                a aVar = (a) this.a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        public a(View view) {
            this.a = view;
        }

        public static int c(Context context) {
            if (e == null) {
                Display defaultDisplay = ((WindowManager) qn1.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return e.intValue();
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        public void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.b.clear();
        }

        public void d(x42 x42Var) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                x42Var.f(iG, iF);
                return;
            }
            if (!this.b.contains(x42Var)) {
                this.b.add(x42Var);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0122a viewTreeObserverOnPreDrawListenerC0122a = new ViewTreeObserverOnPreDrawListenerC0122a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0122a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0122a);
            }
        }

        public final int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            return c(this.a.getContext());
        }

        public final int f() {
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        public final int g() {
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        public final boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        public final boolean i(int i, int i2) {
            return h(i) && h(i2);
        }

        public final void j(int i, int i2) {
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((x42) it.next()).f(i, i2);
            }
        }

        public void k(x42 x42Var) {
            this.b.remove(x42Var);
        }
    }

    public zm2(View view) {
        this.a = (View) qn1.d(view);
        this.b = new a(view);
    }

    @Override // defpackage.rb2
    public void b(x42 x42Var) {
        this.b.d(x42Var);
    }

    public final Object c() {
        return this.a.getTag(g);
    }

    @Override // defpackage.rb2
    public void e(vw1 vw1Var) {
        n(vw1Var);
    }

    @Override // defpackage.rb2
    public void f(x42 x42Var) {
        this.b.k(x42Var);
    }

    public final void g() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || this.e) {
            return;
        }
        this.a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = true;
    }

    @Override // defpackage.zc, defpackage.rb2
    public void j(Drawable drawable) {
        super.j(drawable);
        g();
    }

    @Override // defpackage.rb2
    public vw1 k() {
        Object objC = c();
        if (objC == null) {
            return null;
        }
        if (objC instanceof vw1) {
            return (vw1) objC;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // defpackage.zc, defpackage.rb2
    public void l(Drawable drawable) {
        super.l(drawable);
        this.b.b();
        if (this.d) {
            return;
        }
        m();
    }

    public final void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = false;
    }

    public final void n(Object obj) {
        f = true;
        this.a.setTag(g, obj);
    }

    public String toString() {
        return "Target for: " + this.a;
    }
}
