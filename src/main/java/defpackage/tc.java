package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* loaded from: classes.dex */
public abstract class tc {
    public final Context a;
    public e42 b;
    public e42 c;

    public tc(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof u82)) {
            return menuItem;
        }
        u82 u82Var = (u82) menuItem;
        if (this.b == null) {
            this.b = new e42();
        }
        MenuItem menuItem2 = (MenuItem) this.b.get(u82Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ka1 ka1Var = new ka1(this.a, u82Var);
        this.b.put(u82Var, ka1Var);
        return ka1Var;
    }

    public final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    public final void e() {
        e42 e42Var = this.b;
        if (e42Var != null) {
            e42Var.clear();
        }
        e42 e42Var2 = this.c;
        if (e42Var2 != null) {
            e42Var2.clear();
        }
    }

    public final void f(int i) {
        if (this.b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.b.size()) {
            if (((u82) this.b.i(i2)).getGroupId() == i) {
                this.b.k(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void g(int i) {
        if (this.b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            if (((u82) this.b.i(i2)).getItemId() == i) {
                this.b.k(i2);
                return;
            }
        }
    }
}
