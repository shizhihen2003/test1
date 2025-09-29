package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$drawable;
import androidx.appcompat.R$id;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.Toolbar;
import defpackage.e2;
import defpackage.g00;
import defpackage.me2;
import defpackage.p7;
import defpackage.sm2;
import defpackage.tl2;
import defpackage.vm2;

/* loaded from: classes.dex */
public class b implements g00 {
    public Toolbar a;
    public int b;
    public View c;
    public View d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window.Callback l;
    public boolean m;
    public ActionMenuPresenter n;
    public int o;
    public int p;
    public Drawable q;

    public class a implements View.OnClickListener {
        public final e2 a;

        public a() {
            this.a = new e2(b.this.a.getContext(), 0, R.id.home, 0, 0, b.this.i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b bVar = b.this;
            Window.Callback callback = bVar.l;
            if (callback == null || !bVar.m) {
                return;
            }
            callback.onMenuItemSelected(0, this.a);
        }
    }

    /* renamed from: androidx.appcompat.widget.b$b, reason: collision with other inner class name */
    public class C0009b extends vm2 {
        public boolean a = false;
        public final /* synthetic */ int b;

        public C0009b(int i) {
            this.b = i;
        }

        @Override // defpackage.vm2, defpackage.um2
        public void a(View view) {
            this.a = true;
        }

        @Override // defpackage.um2
        public void b(View view) {
            if (this.a) {
                return;
            }
            b.this.a.setVisibility(this.b);
        }

        @Override // defpackage.vm2, defpackage.um2
        public void c(View view) {
            b.this.a.setVisibility(0);
        }
    }

    public b(Toolbar toolbar, boolean z) {
        this(toolbar, z, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }

    public void A(Drawable drawable) {
        this.f = drawable;
        J();
    }

    public void B(int i) {
        C(i == 0 ? null : getContext().getString(i));
    }

    public void C(CharSequence charSequence) {
        this.k = charSequence;
        H();
    }

    public void D(Drawable drawable) {
        this.g = drawable;
        I();
    }

    public void E(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    public void F(CharSequence charSequence) {
        this.h = true;
        G(charSequence);
    }

    public final void G(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.h) {
                tl2.u0(this.a.getRootView(), charSequence);
            }
        }
    }

    public final void H() {
        if ((this.b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.a.setNavigationContentDescription(this.p);
            } else {
                this.a.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void I() {
        if ((this.b & 4) == 0) {
            this.a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.a;
        Drawable drawable = this.g;
        if (drawable == null) {
            drawable = this.q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void J() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.e;
        }
        this.a.setLogo(drawable);
    }

    @Override // defpackage.g00
    public void a(Menu menu, i.a aVar) {
        if (this.n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.a.getContext());
            this.n = actionMenuPresenter;
            actionMenuPresenter.i(R$id.action_menu_presenter);
        }
        this.n.setCallback(aVar);
        this.a.setMenu((e) menu, this.n);
    }

    @Override // defpackage.g00
    public boolean b() {
        return this.a.isOverflowMenuShowing();
    }

    @Override // defpackage.g00
    public void c() {
        this.m = true;
    }

    @Override // defpackage.g00
    public void collapseActionView() {
        this.a.collapseActionView();
    }

    @Override // defpackage.g00
    public boolean d() {
        return this.a.canShowOverflowMenu();
    }

    @Override // defpackage.g00
    public boolean e() {
        return this.a.isOverflowMenuShowPending();
    }

    @Override // defpackage.g00
    public boolean f() {
        return this.a.hideOverflowMenu();
    }

    @Override // defpackage.g00
    public boolean g() {
        return this.a.showOverflowMenu();
    }

    @Override // defpackage.g00
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.g00
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.g00
    public void h() {
        this.a.dismissPopupMenus();
    }

    @Override // defpackage.g00
    public void i(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.o != 2) {
            return;
        }
        this.a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // defpackage.g00
    public boolean j() {
        return this.a.hasExpandedActionView();
    }

    @Override // defpackage.g00
    public void k(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i2 & 3) != 0) {
                J();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.a.setTitle(this.i);
                    this.a.setSubtitle(this.j);
                } else {
                    this.a.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.a.addView(view);
            } else {
                this.a.removeView(view);
            }
        }
    }

    @Override // defpackage.g00
    public Menu l() {
        return this.a.getMenu();
    }

    @Override // defpackage.g00
    public void m(int i) {
        A(i != 0 ? p7.b(getContext(), i) : null);
    }

    @Override // defpackage.g00
    public int n() {
        return this.o;
    }

    @Override // defpackage.g00
    public sm2 o(int i, long j) {
        return tl2.e(this.a).b(i == 0 ? 1.0f : 0.0f).f(j).h(new C0009b(i));
    }

    @Override // defpackage.g00
    public void p(i.a aVar, e.a aVar2) {
        this.a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // defpackage.g00
    public void q(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.g00
    public ViewGroup r() {
        return this.a;
    }

    @Override // defpackage.g00
    public void s(boolean z) {
    }

    @Override // defpackage.g00
    public void setIcon(int i) {
        setIcon(i != 0 ? p7.b(getContext(), i) : null);
    }

    @Override // defpackage.g00
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // defpackage.g00
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        G(charSequence);
    }

    @Override // defpackage.g00
    public int t() {
        return this.b;
    }

    @Override // defpackage.g00
    public void u() {
    }

    @Override // defpackage.g00
    public void v() {
    }

    @Override // defpackage.g00
    public void w(boolean z) {
        this.a.setCollapsible(z);
    }

    public final int x() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.a.getNavigationIcon();
        return 15;
    }

    public void y(View view) {
        View view2 = this.d;
        if (view2 != null && (this.b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.d = view;
        if (view == null || (this.b & 16) == 0) {
            return;
        }
        this.a.addView(view);
    }

    public void z(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            B(this.p);
        }
    }

    public b(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.o = 0;
        this.p = 0;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        me2 me2VarV = me2.v(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.q = me2VarV.g(R$styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence charSequenceP = me2VarV.p(R$styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceP)) {
                F(charSequenceP);
            }
            CharSequence charSequenceP2 = me2VarV.p(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                E(charSequenceP2);
            }
            Drawable drawableG = me2VarV.g(R$styleable.ActionBar_logo);
            if (drawableG != null) {
                A(drawableG);
            }
            Drawable drawableG2 = me2VarV.g(R$styleable.ActionBar_icon);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.g == null && (drawable = this.q) != null) {
                D(drawable);
            }
            k(me2VarV.k(R$styleable.ActionBar_displayOptions, 0));
            int iN = me2VarV.n(R$styleable.ActionBar_customNavigationLayout, 0);
            if (iN != 0) {
                y(LayoutInflater.from(this.a.getContext()).inflate(iN, (ViewGroup) this.a, false));
                k(this.b | 16);
            }
            int iM = me2VarV.m(R$styleable.ActionBar_height, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = iM;
                this.a.setLayoutParams(layoutParams);
            }
            int iE = me2VarV.e(R$styleable.ActionBar_contentInsetStart, -1);
            int iE2 = me2VarV.e(R$styleable.ActionBar_contentInsetEnd, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.a.setContentInsetsRelative(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = me2VarV.n(R$styleable.ActionBar_titleTextStyle, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iN2);
            }
            int iN3 = me2VarV.n(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iN3);
            }
            int iN4 = me2VarV.n(R$styleable.ActionBar_popupTheme, 0);
            if (iN4 != 0) {
                this.a.setPopupTheme(iN4);
            }
        } else {
            this.b = x();
        }
        me2VarV.w();
        z(i);
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    @Override // defpackage.g00
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        J();
    }
}
