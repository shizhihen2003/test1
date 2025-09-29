package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public class vo2 {
    public static final vo2 b;
    public final l a;

    public static class a {
        public static Field a;
        public static Field b;
        public static Field c;
        public static boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to get visible insets from AttachInfo ");
                sb.append(e.getMessage());
            }
        }

        public static vo2 a(View view) throws IllegalAccessException, IllegalArgumentException {
            if (d && view.isAttachedToWindow()) {
                try {
                    Object obj = a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) b.get(obj);
                        Rect rect2 = (Rect) c.get(obj);
                        if (rect != null && rect2 != null) {
                            vo2 vo2VarA = new b().b(et0.c(rect)).c(et0.c(rect2)).a();
                            vo2VarA.v(vo2VarA);
                            vo2VarA.d(view.getRootView());
                            return vo2VarA;
                        }
                    }
                } catch (IllegalAccessException e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to get insets from AttachInfo. ");
                    sb.append(e.getMessage());
                }
            }
            return null;
        }
    }

    public static class e extends d {
        public e() {
        }

        public e(vo2 vo2Var) {
            super(vo2Var);
        }
    }

    public static class f {
        public final vo2 a;
        public et0[] b;

        public f() {
            this(new vo2((vo2) null));
        }

        public final void a() {
            et0[] et0VarArr = this.b;
            if (et0VarArr != null) {
                et0 et0VarF = et0VarArr[m.b(1)];
                et0 et0VarF2 = this.b[m.b(2)];
                if (et0VarF2 == null) {
                    et0VarF2 = this.a.f(2);
                }
                if (et0VarF == null) {
                    et0VarF = this.a.f(1);
                }
                f(et0.a(et0VarF, et0VarF2));
                et0 et0Var = this.b[m.b(16)];
                if (et0Var != null) {
                    e(et0Var);
                }
                et0 et0Var2 = this.b[m.b(32)];
                if (et0Var2 != null) {
                    c(et0Var2);
                }
                et0 et0Var3 = this.b[m.b(64)];
                if (et0Var3 != null) {
                    g(et0Var3);
                }
            }
        }

        public abstract vo2 b();

        public void c(et0 et0Var) {
        }

        public abstract void d(et0 et0Var);

        public void e(et0 et0Var) {
        }

        public abstract void f(et0 et0Var);

        public void g(et0 et0Var) {
        }

        public f(vo2 vo2Var) {
            this.a = vo2Var;
        }
    }

    public static class g extends l {
        public static boolean h = false;
        public static Method i;
        public static Class j;
        public static Field k;
        public static Field l;
        public final WindowInsets c;
        public et0[] d;
        public et0 e;
        public vo2 f;
        public et0 g;

        public g(vo2 vo2Var, WindowInsets windowInsets) {
            super(vo2Var);
            this.e = null;
            this.c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void A() throws ClassNotFoundException, SecurityException {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to get visible insets. (Reflection error). ");
                sb.append(e.getMessage());
            }
            h = true;
        }

        @SuppressLint({"WrongConstant"})
        private et0 v(int i2, boolean z) {
            et0 et0VarA = et0.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    et0VarA = et0.a(et0VarA, w(i3, z));
                }
            }
            return et0VarA;
        }

        private et0 x() {
            vo2 vo2Var = this.f;
            return vo2Var != null ? vo2Var.h() : et0.e;
        }

        private et0 y(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                A();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return et0.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to get visible insets. (Reflection error). ");
                    sb.append(e.getMessage());
                }
            }
            return null;
        }

        @Override // vo2.l
        public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            et0 et0VarY = y(view);
            if (et0VarY == null) {
                et0VarY = et0.e;
            }
            s(et0VarY);
        }

        @Override // vo2.l
        public void e(vo2 vo2Var) {
            vo2Var.v(this.f);
            vo2Var.u(this.g);
        }

        @Override // vo2.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((g) obj).g);
            }
            return false;
        }

        @Override // vo2.l
        public et0 g(int i2) {
            return v(i2, false);
        }

        @Override // vo2.l
        public et0 h(int i2) {
            return v(i2, true);
        }

        @Override // vo2.l
        public final et0 l() {
            if (this.e == null) {
                this.e = et0.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // vo2.l
        public vo2 n(int i2, int i3, int i4, int i5) {
            b bVar = new b(vo2.y(this.c));
            bVar.c(vo2.p(l(), i2, i3, i4, i5));
            bVar.b(vo2.p(j(), i2, i3, i4, i5));
            return bVar.a();
        }

        @Override // vo2.l
        public boolean p() {
            return this.c.isRound();
        }

        @Override // vo2.l
        @SuppressLint({"WrongConstant"})
        public boolean q(int i2) {
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0 && !z(i3)) {
                    return false;
                }
            }
            return true;
        }

        @Override // vo2.l
        public void r(et0[] et0VarArr) {
            this.d = et0VarArr;
        }

        @Override // vo2.l
        public void s(et0 et0Var) {
            this.g = et0Var;
        }

        @Override // vo2.l
        public void t(vo2 vo2Var) {
            this.f = vo2Var;
        }

        public et0 w(int i2, boolean z) {
            et0 et0VarH;
            int i3;
            if (i2 == 1) {
                return z ? et0.b(0, Math.max(x().b, l().b), 0, 0) : et0.b(0, l().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    et0 et0VarX = x();
                    et0 et0VarJ = j();
                    return et0.b(Math.max(et0VarX.a, et0VarJ.a), 0, Math.max(et0VarX.c, et0VarJ.c), Math.max(et0VarX.d, et0VarJ.d));
                }
                et0 et0VarL = l();
                vo2 vo2Var = this.f;
                et0VarH = vo2Var != null ? vo2Var.h() : null;
                int iMin = et0VarL.d;
                if (et0VarH != null) {
                    iMin = Math.min(iMin, et0VarH.d);
                }
                return et0.b(et0VarL.a, 0, et0VarL.c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return k();
                }
                if (i2 == 32) {
                    return i();
                }
                if (i2 == 64) {
                    return m();
                }
                if (i2 != 128) {
                    return et0.e;
                }
                vo2 vo2Var2 = this.f;
                s40 s40VarE = vo2Var2 != null ? vo2Var2.e() : f();
                return s40VarE != null ? et0.b(s40VarE.b(), s40VarE.d(), s40VarE.c(), s40VarE.a()) : et0.e;
            }
            et0[] et0VarArr = this.d;
            et0VarH = et0VarArr != null ? et0VarArr[m.b(8)] : null;
            if (et0VarH != null) {
                return et0VarH;
            }
            et0 et0VarL2 = l();
            et0 et0VarX2 = x();
            int i4 = et0VarL2.d;
            if (i4 > et0VarX2.d) {
                return et0.b(0, 0, 0, i4);
            }
            et0 et0Var = this.g;
            return (et0Var == null || et0Var.equals(et0.e) || (i3 = this.g.d) <= et0VarX2.d) ? et0.e : et0.b(0, 0, 0, i3);
        }

        public boolean z(int i2) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 8 && i2 != 128) {
                    return true;
                }
            }
            return !w(i2, false).equals(et0.e);
        }

        public g(vo2 vo2Var, g gVar) {
            this(vo2Var, new WindowInsets(gVar.c));
        }
    }

    public static class h extends g {
        public et0 m;

        public h(vo2 vo2Var, WindowInsets windowInsets) {
            super(vo2Var, windowInsets);
            this.m = null;
        }

        @Override // vo2.l
        public vo2 b() {
            return vo2.y(this.c.consumeStableInsets());
        }

        @Override // vo2.l
        public vo2 c() {
            return vo2.y(this.c.consumeSystemWindowInsets());
        }

        @Override // vo2.l
        public final et0 j() {
            if (this.m == null) {
                this.m = et0.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.m;
        }

        @Override // vo2.l
        public boolean o() {
            return this.c.isConsumed();
        }

        @Override // vo2.l
        public void u(et0 et0Var) {
            this.m = et0Var;
        }

        public h(vo2 vo2Var, h hVar) {
            super(vo2Var, hVar);
            this.m = null;
            this.m = hVar.m;
        }
    }

    public static class i extends h {
        public i(vo2 vo2Var, WindowInsets windowInsets) {
            super(vo2Var, windowInsets);
        }

        @Override // vo2.l
        public vo2 a() {
            return vo2.y(this.c.consumeDisplayCutout());
        }

        @Override // vo2.g, vo2.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.c, iVar.c) && Objects.equals(this.g, iVar.g);
        }

        @Override // vo2.l
        public s40 f() {
            return s40.e(this.c.getDisplayCutout());
        }

        @Override // vo2.l
        public int hashCode() {
            return this.c.hashCode();
        }

        public i(vo2 vo2Var, i iVar) {
            super(vo2Var, iVar);
        }
    }

    public static class j extends i {
        public et0 n;
        public et0 o;
        public et0 p;

        public j(vo2 vo2Var, WindowInsets windowInsets) {
            super(vo2Var, windowInsets);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // vo2.l
        public et0 i() {
            if (this.o == null) {
                this.o = et0.d(this.c.getMandatorySystemGestureInsets());
            }
            return this.o;
        }

        @Override // vo2.l
        public et0 k() {
            if (this.n == null) {
                this.n = et0.d(this.c.getSystemGestureInsets());
            }
            return this.n;
        }

        @Override // vo2.l
        public et0 m() {
            if (this.p == null) {
                this.p = et0.d(this.c.getTappableElementInsets());
            }
            return this.p;
        }

        @Override // vo2.g, vo2.l
        public vo2 n(int i, int i2, int i3, int i4) {
            return vo2.y(this.c.inset(i, i2, i3, i4));
        }

        @Override // vo2.h, vo2.l
        public void u(et0 et0Var) {
        }

        public j(vo2 vo2Var, j jVar) {
            super(vo2Var, jVar);
            this.n = null;
            this.o = null;
            this.p = null;
        }
    }

    public static class k extends j {
        public static final vo2 q = vo2.y(WindowInsets.CONSUMED);

        public k(vo2 vo2Var, WindowInsets windowInsets) {
            super(vo2Var, windowInsets);
        }

        @Override // vo2.g, vo2.l
        public final void d(View view) {
        }

        @Override // vo2.g, vo2.l
        public et0 g(int i) {
            return et0.d(this.c.getInsets(n.a(i)));
        }

        @Override // vo2.g, vo2.l
        public et0 h(int i) {
            return et0.d(this.c.getInsetsIgnoringVisibility(n.a(i)));
        }

        @Override // vo2.g, vo2.l
        public boolean q(int i) {
            return this.c.isVisible(n.a(i));
        }

        public k(vo2 vo2Var, k kVar) {
            super(vo2Var, kVar);
        }
    }

    public static class l {
        public static final vo2 b = new b().a().a().b().c();
        public final vo2 a;

        public l(vo2 vo2Var) {
            this.a = vo2Var;
        }

        public vo2 a() {
            return this.a;
        }

        public vo2 b() {
            return this.a;
        }

        public vo2 c() {
            return this.a;
        }

        public void d(View view) {
        }

        public void e(vo2 vo2Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return p() == lVar.p() && o() == lVar.o() && ag1.a(l(), lVar.l()) && ag1.a(j(), lVar.j()) && ag1.a(f(), lVar.f());
        }

        public s40 f() {
            return null;
        }

        public et0 g(int i) {
            return et0.e;
        }

        public et0 h(int i) {
            if ((i & 8) == 0) {
                return et0.e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return ag1.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        public et0 i() {
            return l();
        }

        public et0 j() {
            return et0.e;
        }

        public et0 k() {
            return l();
        }

        public et0 l() {
            return et0.e;
        }

        public et0 m() {
            return l();
        }

        public vo2 n(int i, int i2, int i3, int i4) {
            return b;
        }

        public boolean o() {
            return false;
        }

        public boolean p() {
            return false;
        }

        public boolean q(int i) {
            return true;
        }

        public void r(et0[] et0VarArr) {
        }

        public void s(et0 et0Var) {
        }

        public void t(vo2 vo2Var) {
        }

        public void u(et0 et0Var) {
        }
    }

    public static final class m {
        public static int a() {
            return 8;
        }

        public static int b(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 7;
        }
    }

    public static final class n {
        public static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = k.q;
        } else {
            b = l.b;
        }
    }

    public vo2(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new k(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new j(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new i(this, windowInsets);
        } else {
            this.a = new h(this, windowInsets);
        }
    }

    public static et0 p(et0 et0Var, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, et0Var.a - i2);
        int iMax2 = Math.max(0, et0Var.b - i3);
        int iMax3 = Math.max(0, et0Var.c - i4);
        int iMax4 = Math.max(0, et0Var.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? et0Var : et0.b(iMax, iMax2, iMax3, iMax4);
    }

    public static vo2 y(WindowInsets windowInsets) {
        return z(windowInsets, null);
    }

    public static vo2 z(WindowInsets windowInsets, View view) {
        vo2 vo2Var = new vo2((WindowInsets) rn1.g(windowInsets));
        if (view != null && tl2.U(view)) {
            vo2Var.v(tl2.I(view));
            vo2Var.d(view.getRootView());
        }
        return vo2Var;
    }

    public vo2 a() {
        return this.a.a();
    }

    public vo2 b() {
        return this.a.b();
    }

    public vo2 c() {
        return this.a.c();
    }

    public void d(View view) {
        this.a.d(view);
    }

    public s40 e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vo2) {
            return ag1.a(this.a, ((vo2) obj).a);
        }
        return false;
    }

    public et0 f(int i2) {
        return this.a.g(i2);
    }

    public et0 g(int i2) {
        return this.a.h(i2);
    }

    public et0 h() {
        return this.a.j();
    }

    public int hashCode() {
        l lVar = this.a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public et0 i() {
        return this.a.k();
    }

    public int j() {
        return this.a.l().d;
    }

    public int k() {
        return this.a.l().a;
    }

    public int l() {
        return this.a.l().c;
    }

    public int m() {
        return this.a.l().b;
    }

    public boolean n() {
        return !this.a.l().equals(et0.e);
    }

    public vo2 o(int i2, int i3, int i4, int i5) {
        return this.a.n(i2, i3, i4, i5);
    }

    public boolean q() {
        return this.a.o();
    }

    public boolean r(int i2) {
        return this.a.q(i2);
    }

    public vo2 s(int i2, int i3, int i4, int i5) {
        return new b(this).c(et0.b(i2, i3, i4, i5)).a();
    }

    public void t(et0[] et0VarArr) {
        this.a.r(et0VarArr);
    }

    public void u(et0 et0Var) {
        this.a.s(et0Var);
    }

    public void v(vo2 vo2Var) {
        this.a.t(vo2Var);
    }

    public void w(et0 et0Var) {
        this.a.u(et0Var);
    }

    public WindowInsets x() {
        l lVar = this.a;
        if (lVar instanceof g) {
            return ((g) lVar).c;
        }
        return null;
    }

    public static class c extends f {
        public static Field e = null;
        public static boolean f = false;
        public static Constructor g = null;
        public static boolean h = false;
        public WindowInsets c;
        public et0 d;

        public c() {
            this.c = h();
        }

        private static WindowInsets h() {
            if (!f) {
                try {
                    e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                h = true;
            }
            Constructor constructor = g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // vo2.f
        public vo2 b() {
            a();
            vo2 vo2VarY = vo2.y(this.c);
            vo2VarY.t(this.b);
            vo2VarY.w(this.d);
            return vo2VarY;
        }

        @Override // vo2.f
        public void d(et0 et0Var) {
            this.d = et0Var;
        }

        @Override // vo2.f
        public void f(et0 et0Var) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(et0Var.a, et0Var.b, et0Var.c, et0Var.d);
            }
        }

        public c(vo2 vo2Var) {
            super(vo2Var);
            this.c = vo2Var.x();
        }
    }

    public static class d extends f {
        public final WindowInsets.Builder c;

        public d() {
            this.c = cp2.a();
        }

        @Override // vo2.f
        public vo2 b() {
            a();
            vo2 vo2VarY = vo2.y(this.c.build());
            vo2VarY.t(this.b);
            return vo2VarY;
        }

        @Override // vo2.f
        public void c(et0 et0Var) {
            this.c.setMandatorySystemGestureInsets(et0Var.e());
        }

        @Override // vo2.f
        public void d(et0 et0Var) {
            this.c.setStableInsets(et0Var.e());
        }

        @Override // vo2.f
        public void e(et0 et0Var) {
            this.c.setSystemGestureInsets(et0Var.e());
        }

        @Override // vo2.f
        public void f(et0 et0Var) {
            this.c.setSystemWindowInsets(et0Var.e());
        }

        @Override // vo2.f
        public void g(et0 et0Var) {
            this.c.setTappableElementInsets(et0Var.e());
        }

        public d(vo2 vo2Var) {
            WindowInsets.Builder builderA;
            super(vo2Var);
            WindowInsets windowInsetsX = vo2Var.x();
            if (windowInsetsX != null) {
                builderA = dp2.a(windowInsetsX);
            } else {
                builderA = cp2.a();
            }
            this.c = builderA;
        }
    }

    public static final class b {
        public final f a;

        public b() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e();
            } else if (i >= 29) {
                this.a = new d();
            } else {
                this.a = new c();
            }
        }

        public vo2 a() {
            return this.a.b();
        }

        public b b(et0 et0Var) {
            this.a.d(et0Var);
            return this;
        }

        public b c(et0 et0Var) {
            this.a.f(et0Var);
            return this;
        }

        public b(vo2 vo2Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e(vo2Var);
            } else if (i >= 29) {
                this.a = new d(vo2Var);
            } else {
                this.a = new c(vo2Var);
            }
        }
    }

    public vo2(vo2 vo2Var) {
        if (vo2Var != null) {
            l lVar = vo2Var.a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (lVar instanceof k)) {
                this.a = new k(this, (k) lVar);
            } else if (i2 >= 29 && (lVar instanceof j)) {
                this.a = new j(this, (j) lVar);
            } else if (i2 >= 28 && (lVar instanceof i)) {
                this.a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.a = new g(this, (g) lVar);
            } else {
                this.a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.a = new l(this);
    }
}
