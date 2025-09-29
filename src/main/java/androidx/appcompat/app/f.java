package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import defpackage.d2;
import defpackage.df2;
import defpackage.f2;
import defpackage.g00;
import defpackage.sm2;
import defpackage.t82;
import defpackage.tl2;
import defpackage.tm2;
import defpackage.um2;
import defpackage.vm2;
import defpackage.wm2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    public static final Interpolator E = new AccelerateInterpolator();
    public static final Interpolator F = new DecelerateInterpolator();
    public boolean A;
    public Context a;
    public Context b;
    public Activity c;
    public ActionBarOverlayLayout d;
    public ActionBarContainer e;
    public g00 f;
    public ActionBarContextView g;
    public View h;
    public ScrollingTabContainerView i;
    public boolean l;
    public d m;
    public f2 n;
    public f2.a o;
    public boolean p;
    public boolean r;
    public boolean u;
    public boolean v;
    public boolean w;
    public tm2 y;
    public boolean z;
    public ArrayList j = new ArrayList();
    public int k = -1;
    public ArrayList q = new ArrayList();
    public int s = 0;
    public boolean t = true;
    public boolean x = true;
    public final um2 B = new a();
    public final um2 C = new b();
    public final wm2 D = new c();

    public class a extends vm2 {
        public a() {
        }

        @Override // defpackage.um2
        public void b(View view) {
            View view2;
            f fVar = f.this;
            if (fVar.t && (view2 = fVar.h) != null) {
                view2.setTranslationY(0.0f);
                f.this.e.setTranslationY(0.0f);
            }
            f.this.e.setVisibility(8);
            f.this.e.setTransitioning(false);
            f fVar2 = f.this;
            fVar2.y = null;
            fVar2.y();
            ActionBarOverlayLayout actionBarOverlayLayout = f.this.d;
            if (actionBarOverlayLayout != null) {
                tl2.o0(actionBarOverlayLayout);
            }
        }
    }

    public class b extends vm2 {
        public b() {
        }

        @Override // defpackage.um2
        public void b(View view) {
            f fVar = f.this;
            fVar.y = null;
            fVar.e.requestLayout();
        }
    }

    public class c implements wm2 {
        public c() {
        }

        @Override // defpackage.wm2
        public void a(View view) {
            ((View) f.this.e.getParent()).invalidate();
        }
    }

    public class d extends f2 implements e.a {
        public final Context c;
        public final androidx.appcompat.view.menu.e d;
        public f2.a e;
        public WeakReference f;

        public d(Context context, f2.a aVar) {
            this.c = context;
            this.e = aVar;
            androidx.appcompat.view.menu.e defaultShowAsAction = new androidx.appcompat.view.menu.e(context).setDefaultShowAsAction(1);
            this.d = defaultShowAsAction;
            defaultShowAsAction.setCallback(this);
        }

        @Override // defpackage.f2
        public void a() {
            f fVar = f.this;
            if (fVar.m != this) {
                return;
            }
            if (f.x(fVar.u, fVar.v, false)) {
                this.e.b(this);
            } else {
                f fVar2 = f.this;
                fVar2.n = this;
                fVar2.o = this.e;
            }
            this.e = null;
            f.this.w(false);
            f.this.g.g();
            f fVar3 = f.this;
            fVar3.d.setHideOnContentScrollEnabled(fVar3.A);
            f.this.m = null;
        }

        @Override // defpackage.f2
        public View b() {
            WeakReference weakReference = this.f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // defpackage.f2
        public Menu c() {
            return this.d;
        }

        @Override // defpackage.f2
        public MenuInflater d() {
            return new t82(this.c);
        }

        @Override // defpackage.f2
        public CharSequence e() {
            return f.this.g.getSubtitle();
        }

        @Override // defpackage.f2
        public CharSequence g() {
            return f.this.g.getTitle();
        }

        @Override // defpackage.f2
        public void i() {
            if (f.this.m != this) {
                return;
            }
            this.d.stopDispatchingItemsChanged();
            try {
                this.e.d(this, this.d);
            } finally {
                this.d.startDispatchingItemsChanged();
            }
        }

        @Override // defpackage.f2
        public boolean j() {
            return f.this.g.j();
        }

        @Override // defpackage.f2
        public void k(View view) {
            f.this.g.setCustomView(view);
            this.f = new WeakReference(view);
        }

        @Override // defpackage.f2
        public void l(int i) {
            m(f.this.a.getResources().getString(i));
        }

        @Override // defpackage.f2
        public void m(CharSequence charSequence) {
            f.this.g.setSubtitle(charSequence);
        }

        @Override // defpackage.f2
        public void o(int i) {
            p(f.this.a.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            f2.a aVar = this.e;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(androidx.appcompat.view.menu.e eVar) {
            if (this.e == null) {
                return;
            }
            i();
            f.this.g.l();
        }

        @Override // defpackage.f2
        public void p(CharSequence charSequence) {
            f.this.g.setTitle(charSequence);
        }

        @Override // defpackage.f2
        public void q(boolean z) {
            super.q(z);
            f.this.g.setTitleOptional(z);
        }

        public boolean r() {
            this.d.stopDispatchingItemsChanged();
            try {
                return this.e.c(this, this.d);
            } finally {
                this.d.startDispatchingItemsChanged();
            }
        }
    }

    public f(Activity activity, boolean z) {
        this.c = activity;
        View decorView = activity.getWindow().getDecorView();
        E(decorView);
        if (z) {
            return;
        }
        this.h = decorView.findViewById(R.id.content);
    }

    public static boolean x(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    public void A(boolean z) {
        View view;
        View view2;
        tm2 tm2Var = this.y;
        if (tm2Var != null) {
            tm2Var.a();
        }
        this.e.setVisibility(0);
        if (this.s == 0 && (this.z || z)) {
            this.e.setTranslationY(0.0f);
            float f = -this.e.getHeight();
            if (z) {
                this.e.getLocationInWindow(new int[]{0, 0});
                f -= r5[1];
            }
            this.e.setTranslationY(f);
            tm2 tm2Var2 = new tm2();
            sm2 sm2VarM = tl2.e(this.e).m(0.0f);
            sm2VarM.k(this.D);
            tm2Var2.c(sm2VarM);
            if (this.t && (view2 = this.h) != null) {
                view2.setTranslationY(f);
                tm2Var2.c(tl2.e(this.h).m(0.0f));
            }
            tm2Var2.f(F);
            tm2Var2.e(250L);
            tm2Var2.g(this.C);
            this.y = tm2Var2;
            tm2Var2.h();
        } else {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(0.0f);
            if (this.t && (view = this.h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            tl2.o0(actionBarOverlayLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g00 B(View view) {
        if (view instanceof g00) {
            return (g00) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    public int C() {
        return this.f.n();
    }

    public final void D() {
        if (this.w) {
            this.w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            N(false);
        }
    }

    public final void E(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f = B(view.findViewById(R$id.action_bar));
        this.g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.e = actionBarContainer;
        g00 g00Var = this.f;
        if (g00Var == null || this.g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = g00Var.getContext();
        boolean z = (this.f.t() & 4) != 0;
        if (z) {
            this.l = true;
        }
        d2 d2VarB = d2.b(this.a);
        K(d2VarB.a() || z);
        I(d2VarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            J(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            H(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void F(boolean z) {
        G(z ? 4 : 0, 4);
    }

    public void G(int i, int i2) {
        int iT = this.f.t();
        if ((i2 & 4) != 0) {
            this.l = true;
        }
        this.f.k((i & i2) | ((~i2) & iT));
    }

    public void H(float f) {
        tl2.z0(this.e, f);
    }

    public final void I(boolean z) {
        this.r = z;
        if (z) {
            this.e.setTabContainer(null);
            this.f.i(this.i);
        } else {
            this.f.i(null);
            this.e.setTabContainer(this.i);
        }
        boolean z2 = C() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.i;
        if (scrollingTabContainerView != null) {
            if (z2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.d;
                if (actionBarOverlayLayout != null) {
                    tl2.o0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f.w(!this.r && z2);
        this.d.setHasNonEmbeddedTabs(!this.r && z2);
    }

    public void J(boolean z) {
        if (z && !this.d.q()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z;
        this.d.setHideOnContentScrollEnabled(z);
    }

    public void K(boolean z) {
        this.f.s(z);
    }

    public final boolean L() {
        return tl2.V(this.e);
    }

    public final void M() {
        if (this.w) {
            return;
        }
        this.w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        N(false);
    }

    public final void N(boolean z) {
        if (x(this.u, this.v, this.w)) {
            if (this.x) {
                return;
            }
            this.x = true;
            A(z);
            return;
        }
        if (this.x) {
            this.x = false;
            z(z);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.v) {
            this.v = false;
            N(true);
        }
    }

    @Override // androidx.appcompat.app.a
    public void addOnMenuVisibilityListener(a.b bVar) {
        this.q.add(bVar);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z) {
        this.t = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.v) {
            return;
        }
        this.v = true;
        N(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        tm2 tm2Var = this.y;
        if (tm2Var != null) {
            tm2Var.a();
            this.y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(int i) {
        this.s = i;
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        g00 g00Var = this.f;
        if (g00Var == null || !g00Var.j()) {
            return false;
        }
        this.f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z) {
        if (z == this.p) {
            return;
        }
        this.p = z;
        if (this.q.size() <= 0) {
            return;
        }
        df2.a(this.q.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f.t();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        I(d2.b(this.a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i, KeyEvent keyEvent) {
        Menu menuC;
        d dVar = this.m;
        if (dVar == null || (menuC = dVar.c()) == null) {
            return false;
        }
        menuC.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuC.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z) {
        if (this.l) {
            return;
        }
        F(z);
    }

    @Override // androidx.appcompat.app.a
    public void removeOnMenuVisibilityListener(a.b bVar) {
        this.q.remove(bVar);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z) {
        G(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z) {
        tm2 tm2Var;
        this.z = z;
        if (z || (tm2Var = this.y) == null) {
            return;
        }
        tm2Var.a();
    }

    @Override // androidx.appcompat.app.a
    public void u(CharSequence charSequence) {
        this.f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public f2 v(f2.a aVar) {
        d dVar = this.m;
        if (dVar != null) {
            dVar.a();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.k();
        d dVar2 = new d(this.g.getContext(), aVar);
        if (!dVar2.r()) {
            return null;
        }
        this.m = dVar2;
        dVar2.i();
        this.g.h(dVar2);
        w(true);
        return dVar2;
    }

    public void w(boolean z) {
        sm2 sm2VarO;
        sm2 sm2VarF;
        if (z) {
            M();
        } else {
            D();
        }
        if (!L()) {
            if (z) {
                this.f.q(4);
                this.g.setVisibility(0);
                return;
            } else {
                this.f.q(0);
                this.g.setVisibility(8);
                return;
            }
        }
        if (z) {
            sm2VarF = this.f.o(4, 100L);
            sm2VarO = this.g.f(0, 200L);
        } else {
            sm2VarO = this.f.o(0, 200L);
            sm2VarF = this.g.f(8, 100L);
        }
        tm2 tm2Var = new tm2();
        tm2Var.d(sm2VarF, sm2VarO);
        tm2Var.h();
    }

    public void y() {
        f2.a aVar = this.o;
        if (aVar != null) {
            aVar.b(this.n);
            this.n = null;
            this.o = null;
        }
    }

    public void z(boolean z) {
        View view;
        tm2 tm2Var = this.y;
        if (tm2Var != null) {
            tm2Var.a();
        }
        if (this.s != 0 || (!this.z && !z)) {
            this.B.b(null);
            return;
        }
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        tm2 tm2Var2 = new tm2();
        float f = -this.e.getHeight();
        if (z) {
            this.e.getLocationInWindow(new int[]{0, 0});
            f -= r5[1];
        }
        sm2 sm2VarM = tl2.e(this.e).m(f);
        sm2VarM.k(this.D);
        tm2Var2.c(sm2VarM);
        if (this.t && (view = this.h) != null) {
            tm2Var2.c(tl2.e(view).m(f));
        }
        tm2Var2.f(E);
        tm2Var2.e(250L);
        tm2Var2.g(this.B);
        this.y = tm2Var2;
        tm2Var2.h();
    }

    public f(Dialog dialog) {
        E(dialog.getWindow().getDecorView());
    }
}
