package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes.dex */
public abstract class f2 {
    public Object a;
    public boolean b;

    public interface a {
        boolean a(f2 f2Var, MenuItem menuItem);

        void b(f2 f2Var);

        boolean c(f2 f2Var, Menu menu);

        boolean d(f2 f2Var, Menu menu);
    }

    public abstract void a();

    public abstract View b();

    public abstract Menu c();

    public abstract MenuInflater d();

    public abstract CharSequence e();

    public Object f() {
        return this.a;
    }

    public abstract CharSequence g();

    public boolean h() {
        return this.b;
    }

    public abstract void i();

    public abstract boolean j();

    public abstract void k(View view);

    public abstract void l(int i);

    public abstract void m(CharSequence charSequence);

    public void n(Object obj) {
        this.a = obj;
    }

    public abstract void o(int i);

    public abstract void p(CharSequence charSequence);

    public void q(boolean z) {
        this.b = z;
    }
}
