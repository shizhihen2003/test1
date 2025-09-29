package defpackage;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import defpackage.xp2;
import okio.Segment;

/* loaded from: classes.dex */
public final class xp2 {
    public final e a;

    public static class a extends e {
        public final Window a;
        public final View b;

        public a(Window window, View view) {
            this.a = window;
            this.b = view;
        }

        public static /* synthetic */ void h(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        @Override // xp2.e
        public void a(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    g(i2);
                }
            }
        }

        @Override // xp2.e
        public void addOnControllableInsetsChangedListener(f fVar) {
        }

        @Override // xp2.e
        public void e(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    k(i2);
                }
            }
        }

        public final void g(int i) {
            if (i == 1) {
                i(4);
            } else if (i == 2) {
                i(2);
            } else {
                if (i != 8) {
                    return;
                }
                ((InputMethodManager) this.a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.a.getDecorView().getWindowToken(), 0);
            }
        }

        public void i(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void j(int i) {
            this.a.addFlags(i);
        }

        public final void k(int i) {
            if (i == 1) {
                l(4);
                m(1024);
                return;
            }
            if (i == 2) {
                l(2);
                return;
            }
            if (i != 8) {
                return;
            }
            final View viewFindViewById = this.b;
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = this.a.getCurrentFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.a.findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: wp2
                @Override // java.lang.Runnable
                public final void run() {
                    xp2.a.h(viewFindViewById);
                }
            });
        }

        public void l(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public void m(int i) {
            this.a.clearFlags(i);
        }

        @Override // xp2.e
        public void removeOnControllableInsetsChangedListener(f fVar) {
        }
    }

    public static class b extends a {
        public b(Window window, View view) {
            super(window, view);
        }

        @Override // xp2.e
        public boolean b() {
            return (this.a.getDecorView().getSystemUiVisibility() & Segment.SIZE) != 0;
        }

        @Override // xp2.e
        public void d(boolean z) {
            if (!z) {
                l(Segment.SIZE);
                return;
            }
            m(67108864);
            j(Integer.MIN_VALUE);
            i(Segment.SIZE);
        }
    }

    public static class c extends b {
        public c(Window window, View view) {
            super(window, view);
        }

        @Override // xp2.e
        public void c(boolean z) {
            if (!z) {
                l(16);
                return;
            }
            m(134217728);
            j(Integer.MIN_VALUE);
            i(16);
        }
    }

    public static class d extends e {
        public final xp2 a;
        public final WindowInsetsController b;
        public final e42 c;
        public Window d;

        public d(Window window, xp2 xp2Var) {
            this(window.getInsetsController(), xp2Var);
            this.d = window;
        }

        @Override // xp2.e
        public void a(int i) {
            this.b.hide(i);
        }

        @Override // xp2.e
        public void addOnControllableInsetsChangedListener(final f fVar) {
            if (this.c.containsKey(fVar)) {
                return;
            }
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener(fVar) { // from class: gq2
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i) {
                    this.a.g(null, windowInsetsController, i);
                }
            };
            this.c.put(fVar, onControllableInsetsChangedListener);
            this.b.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
        }

        @Override // xp2.e
        public boolean b() {
            return (this.b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // xp2.e
        public void c(boolean z) {
            if (z) {
                if (this.d != null) {
                    h(16);
                }
                this.b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.d != null) {
                    i(16);
                }
                this.b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // xp2.e
        public void d(boolean z) {
            if (z) {
                if (this.d != null) {
                    h(Segment.SIZE);
                }
                this.b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.d != null) {
                    i(Segment.SIZE);
                }
                this.b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // xp2.e
        public void e(int i) {
            Window window = this.d;
            if (window != null && (i & 8) != 0 && Build.VERSION.SDK_INT < 32) {
                ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
            }
            this.b.show(i);
        }

        public final /* synthetic */ void g(f fVar, WindowInsetsController windowInsetsController, int i) {
            if (this.b == windowInsetsController) {
                fVar.a(this.a, i);
            }
        }

        public void h(int i) {
            View decorView = this.d.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void i(int i) {
            View decorView = this.d.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        @Override // xp2.e
        public void removeOnControllableInsetsChangedListener(f fVar) {
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListenerA = zp2.a(this.c.remove(fVar));
            if (onControllableInsetsChangedListenerA != null) {
                this.b.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListenerA);
            }
        }

        public d(WindowInsetsController windowInsetsController, xp2 xp2Var) {
            this.c = new e42();
            this.b = windowInsetsController;
            this.a = xp2Var;
        }
    }

    public static class e {
        public abstract void a(int i);

        public void addOnControllableInsetsChangedListener(f fVar) {
        }

        public abstract boolean b();

        public void c(boolean z) {
        }

        public abstract void d(boolean z);

        public abstract void e(int i);

        public void removeOnControllableInsetsChangedListener(f fVar) {
        }
    }

    public interface f {
        void a(xp2 xp2Var, int i);
    }

    public xp2(WindowInsetsController windowInsetsController) {
        this.a = new d(windowInsetsController, this);
    }

    public static xp2 f(WindowInsetsController windowInsetsController) {
        return new xp2(windowInsetsController);
    }

    public void a(int i) {
        this.a.a(i);
    }

    public void addOnControllableInsetsChangedListener(f fVar) {
        this.a.addOnControllableInsetsChangedListener(fVar);
    }

    public boolean b() {
        return this.a.b();
    }

    public void c(boolean z) {
        this.a.c(z);
    }

    public void d(boolean z) {
        this.a.d(z);
    }

    public void e(int i) {
        this.a.e(i);
    }

    public void removeOnControllableInsetsChangedListener(f fVar) {
        this.a.removeOnControllableInsetsChangedListener(fVar);
    }

    public xp2(Window window, View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new d(window, this);
        } else if (i >= 26) {
            this.a = new c(window, view);
        } else {
            this.a = new b(window, view);
        }
    }
}
