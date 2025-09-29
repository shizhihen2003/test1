package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class g {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final FragmentManager b;

    public static final class a {
        public final FragmentManager.k a;
        public final boolean b;

        public a(FragmentManager.k kVar, boolean z) {
            this.a = kVar;
            this.b = z;
        }
    }

    public g(FragmentManager fragmentManager) {
        this.b = fragmentManager;
    }

    public void a(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().a(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.a(this.b, fragment, bundle);
            }
        }
    }

    public void b(Fragment fragment, boolean z) {
        Context contextF = this.b.v0().f();
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().b(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.b(this.b, fragment, contextF);
            }
        }
    }

    public void c(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().c(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.c(this.b, fragment, bundle);
            }
        }
    }

    public void d(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().d(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.d(this.b, fragment);
            }
        }
    }

    public void e(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().e(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.e(this.b, fragment);
            }
        }
    }

    public void f(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().f(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.f(this.b, fragment);
            }
        }
    }

    public void g(Fragment fragment, boolean z) {
        Context contextF = this.b.v0().f();
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().g(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.g(this.b, fragment, contextF);
            }
        }
    }

    public void h(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().h(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.h(this.b, fragment, bundle);
            }
        }
    }

    public void i(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().i(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.i(this.b, fragment);
            }
        }
    }

    public void j(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().j(fragment, bundle, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.j(this.b, fragment, bundle);
            }
        }
    }

    public void k(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().k(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.k(this.b, fragment);
            }
        }
    }

    public void l(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().l(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.l(this.b, fragment);
            }
        }
    }

    public void m(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().m(fragment, view, bundle, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.m(this.b, fragment, view, bundle);
            }
        }
    }

    public void n(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().n(fragment, true);
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!z || aVar.b) {
                aVar.a.n(this.b, fragment);
            }
        }
    }

    public void o(FragmentManager.k kVar, boolean z) {
        this.a.add(new a(kVar, z));
    }

    public void p(FragmentManager.k kVar) {
        synchronized (this.a) {
            try {
                int size = this.a.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    if (((a) this.a.get(i)).a == kVar) {
                        this.a.remove(i);
                        break;
                    }
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
