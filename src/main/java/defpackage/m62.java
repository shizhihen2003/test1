package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import defpackage.f2;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class m62 extends f2 implements e.a {
    public Context c;
    public ActionBarContextView d;
    public f2.a e;
    public WeakReference f;
    public boolean g;
    public boolean i;
    public e j;

    public m62(Context context, ActionBarContextView actionBarContextView, f2.a aVar, boolean z) {
        this.c = context;
        this.d = actionBarContextView;
        this.e = aVar;
        e defaultShowAsAction = new e(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.j = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
        this.i = z;
    }

    @Override // defpackage.f2
    public void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.e.b(this);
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
        return this.j;
    }

    @Override // defpackage.f2
    public MenuInflater d() {
        return new t82(this.d.getContext());
    }

    @Override // defpackage.f2
    public CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // defpackage.f2
    public CharSequence g() {
        return this.d.getTitle();
    }

    @Override // defpackage.f2
    public void i() {
        this.e.d(this, this.j);
    }

    @Override // defpackage.f2
    public boolean j() {
        return this.d.j();
    }

    @Override // defpackage.f2
    public void k(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.f2
    public void l(int i) {
        m(this.c.getString(i));
    }

    @Override // defpackage.f2
    public void m(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // defpackage.f2
    public void o(int i) {
        p(this.c.getString(i));
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean onMenuItemSelected(e eVar, MenuItem menuItem) {
        return this.e.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void onMenuModeChange(e eVar) {
        i();
        this.d.l();
    }

    @Override // defpackage.f2
    public void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // defpackage.f2
    public void q(boolean z) {
        super.q(z);
        this.d.setTitleOptional(z);
    }
}
