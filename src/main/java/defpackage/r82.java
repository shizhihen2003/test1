package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.f2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r82 extends ActionMode {
    public final Context a;
    public final f2 b;

    public static class a implements f2.a {
        public final ActionMode.Callback a;
        public final Context b;
        public final ArrayList c = new ArrayList();
        public final e42 d = new e42();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        @Override // f2.a
        public boolean a(f2 f2Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(f2Var), new ka1(this.b, (u82) menuItem));
        }

        @Override // f2.a
        public void b(f2 f2Var) {
            this.a.onDestroyActionMode(e(f2Var));
        }

        @Override // f2.a
        public boolean c(f2 f2Var, Menu menu) {
            return this.a.onCreateActionMode(e(f2Var), f(menu));
        }

        @Override // f2.a
        public boolean d(f2 f2Var, Menu menu) {
            return this.a.onPrepareActionMode(e(f2Var), f(menu));
        }

        public ActionMode e(f2 f2Var) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                r82 r82Var = (r82) this.c.get(i);
                if (r82Var != null && r82Var.b == f2Var) {
                    return r82Var;
                }
            }
            r82 r82Var2 = new r82(this.b, f2Var);
            this.c.add(r82Var2);
            return r82Var2;
        }

        public final Menu f(Menu menu) {
            Menu menu2 = (Menu) this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            na1 na1Var = new na1(this.b, (s82) menu);
            this.d.put(menu, na1Var);
            return na1Var;
        }
    }

    public r82(Context context, f2 f2Var) {
        this.a = context;
        this.b = f2Var;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new na1(this.a, (s82) this.b.c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.n(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.p(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.q(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.l(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.o(i);
    }
}
