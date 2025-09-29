package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.MenuPopupWindow;
import defpackage.la1;
import defpackage.tl2;

/* loaded from: classes.dex */
public final class k extends la1 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public static final int z = R$layout.abc_popup_menu_item_layout;
    public final Context b;
    public final e c;
    public final d d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int i;
    public final MenuPopupWindow j;
    public PopupWindow.OnDismissListener p;
    public View q;
    public View r;
    public i.a s;
    public ViewTreeObserver t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean y;
    public final ViewTreeObserver.OnGlobalLayoutListener m = new a();
    public final View.OnAttachStateChangeListener n = new b();
    public int x = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!k.this.isShowing() || k.this.j.y()) {
                return;
            }
            View view = k.this.r;
            if (view == null || !view.isShown()) {
                k.this.dismiss();
            } else {
                k.this.j.show();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = k.this.t;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    k.this.t = view.getViewTreeObserver();
                }
                k kVar = k.this;
                kVar.t.removeGlobalOnLayoutListener(kVar.m);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public k(Context context, e eVar, View view, int i, int i2, boolean z2) {
        this.b = context;
        this.c = eVar;
        this.e = z2;
        this.d = new d(eVar, LayoutInflater.from(context), z2, z);
        this.g = i;
        this.i = i2;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.q = view;
        this.j = new MenuPopupWindow(context, null, i, i2);
        eVar.addMenuPresenter(this, context);
    }

    @Override // defpackage.la1
    public void a(e eVar) {
    }

    @Override // defpackage.u32
    public void dismiss() {
        if (isShowing()) {
            this.j.dismiss();
        }
    }

    @Override // defpackage.la1
    public void e(View view) {
        this.q = view;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean flagActionItems() {
        return false;
    }

    @Override // defpackage.u32
    public ListView g() {
        return this.j.g();
    }

    @Override // defpackage.la1
    public void h(boolean z2) {
        this.d.d(z2);
    }

    @Override // defpackage.la1
    public void i(int i) {
        this.x = i;
    }

    @Override // defpackage.u32
    public boolean isShowing() {
        return !this.u && this.j.isShowing();
    }

    @Override // defpackage.la1
    public void j(int i) {
        this.j.c(i);
    }

    @Override // defpackage.la1
    public void k(boolean z2) {
        this.y = z2;
    }

    @Override // defpackage.la1
    public void l(int i) {
        this.j.i(i);
    }

    public final boolean o() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.u || (view = this.q) == null) {
            return false;
        }
        this.r = view;
        this.j.setOnDismissListener(this);
        this.j.setOnItemClickListener(this);
        this.j.G(true);
        View view2 = this.r;
        boolean z2 = this.t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.t = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.m);
        }
        view2.addOnAttachStateChangeListener(this.n);
        this.j.A(view2);
        this.j.D(this.x);
        if (!this.v) {
            this.w = la1.d(this.d, null, this.b, this.f);
            this.v = true;
        }
        this.j.C(this.w);
        this.j.F(2);
        this.j.E(c());
        this.j.show();
        ListView listViewG = this.j.g();
        listViewG.setOnKeyListener(this);
        if (this.y && this.c.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewG, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.c.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            listViewG.addHeaderView(frameLayout, null, false);
        }
        this.j.m(this.d);
        this.j.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void onCloseMenu(e eVar, boolean z2) {
        if (eVar != this.c) {
            return;
        }
        dismiss();
        i.a aVar = this.s;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z2);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.u = true;
        this.c.close();
        ViewTreeObserver viewTreeObserver = this.t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.t = this.r.getViewTreeObserver();
            }
            this.t.removeGlobalOnLayoutListener(this.m);
            this.t = null;
        }
        this.r.removeOnAttachStateChangeListener(this.n);
        PopupWindow.OnDismissListener onDismissListener = this.p;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean onSubMenuSelected(l lVar) {
        if (lVar.hasVisibleItems()) {
            h hVar = new h(this.b, lVar, this.r, this.e, this.g, this.i);
            hVar.i(this.s);
            hVar.g(la1.m(lVar));
            hVar.setOnDismissListener(this.p);
            this.p = null;
            this.c.close(false);
            int iA = this.j.a();
            int iL = this.j.l();
            if ((Gravity.getAbsoluteGravity(this.x, tl2.B(this.q)) & 7) == 5) {
                iA += this.q.getWidth();
            }
            if (hVar.m(iA, iL)) {
                i.a aVar = this.s;
                if (aVar == null) {
                    return true;
                }
                aVar.a(lVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void setCallback(i.a aVar) {
        this.s = aVar;
    }

    @Override // defpackage.la1
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.p = onDismissListener;
    }

    @Override // defpackage.u32
    public void show() {
        if (!o()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void updateMenuView(boolean z2) {
        this.v = false;
        d dVar = this.d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }
}
