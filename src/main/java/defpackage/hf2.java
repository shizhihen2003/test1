package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
public class hf2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static hf2 n;
    public static hf2 p;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final Runnable d = new Runnable() { // from class: ff2
        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            this.a.e();
        }
    };
    public final Runnable e = new Runnable() { // from class: gf2
        @Override // java.lang.Runnable
        public final void run() {
            this.a.d();
        }
    };
    public int f;
    public int g;
    public if2 i;
    public boolean j;
    public boolean m;

    public hf2(View view, CharSequence charSequence) {
        this.a = view;
        this.b = charSequence;
        this.c = vl2.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void g(hf2 hf2Var) {
        hf2 hf2Var2 = n;
        if (hf2Var2 != null) {
            hf2Var2.b();
        }
        n = hf2Var;
        if (hf2Var != null) {
            hf2Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        hf2 hf2Var = n;
        if (hf2Var != null && hf2Var.a == view) {
            g(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new hf2(view, charSequence);
            return;
        }
        hf2 hf2Var2 = p;
        if (hf2Var2 != null && hf2Var2.a == view) {
            hf2Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public final void b() {
        this.a.removeCallbacks(this.d);
    }

    public final void c() {
        this.m = true;
    }

    public void d() {
        if (p == this) {
            p = null;
            if2 if2Var = this.i;
            if (if2Var != null) {
                if2Var.c();
                this.i = null;
                c();
                this.a.removeOnAttachStateChangeListener(this);
            }
        }
        if (n == this) {
            g(null);
        }
        this.a.removeCallbacks(this.e);
    }

    public final /* synthetic */ void e() throws Resources.NotFoundException {
        i(false);
    }

    public final void f() {
        this.a.postDelayed(this.d, ViewConfiguration.getLongPressTimeout());
    }

    public void i(boolean z) throws Resources.NotFoundException {
        long longPressTimeout;
        long j;
        long j2;
        if (tl2.U(this.a)) {
            g(null);
            hf2 hf2Var = p;
            if (hf2Var != null) {
                hf2Var.d();
            }
            p = this;
            this.j = z;
            if2 if2Var = new if2(this.a.getContext());
            this.i = if2Var;
            if2Var.e(this.a, this.f, this.g, this.j, this.b);
            this.a.addOnAttachStateChangeListener(this);
            if (this.j) {
                j2 = 2500;
            } else {
                if ((tl2.N(this.a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            this.a.removeCallbacks(this.e);
            this.a.postDelayed(this.e, j2);
        }
    }

    public final boolean j(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.m && Math.abs(x - this.f) <= this.c && Math.abs(y - this.g) <= this.c) {
            return false;
        }
        this.f = x;
        this.g = y;
        this.m = false;
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.i != null && this.j) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.a.isEnabled() && this.i == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f = view.getWidth() / 2;
        this.g = view.getHeight() / 2;
        i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
