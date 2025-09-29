package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class ha1 {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final Map c = new HashMap();

    public static class a {
        public final Lifecycle a;
        public LifecycleEventObserver b;

        public a(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
            this.a = lifecycle;
            this.b = lifecycleEventObserver;
            lifecycle.addObserver(lifecycleEventObserver);
        }

        public void a() {
            this.a.removeObserver(this.b);
            this.b = null;
        }
    }

    public ha1(Runnable runnable) {
        this.a = runnable;
    }

    public void c(ma1 ma1Var) {
        this.b.add(ma1Var);
        this.a.run();
    }

    public void d(final ma1 ma1Var, LifecycleOwner lifecycleOwner) {
        c(ma1Var);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        a aVar = (a) this.c.remove(ma1Var);
        if (aVar != null) {
            aVar.a();
        }
        this.c.put(ma1Var, new a(lifecycle, new LifecycleEventObserver() { // from class: fa1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                this.a.f(ma1Var, lifecycleOwner2, event);
            }
        }));
    }

    public void e(final ma1 ma1Var, LifecycleOwner lifecycleOwner, final Lifecycle.State state) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        a aVar = (a) this.c.remove(ma1Var);
        if (aVar != null) {
            aVar.a();
        }
        this.c.put(ma1Var, new a(lifecycle, new LifecycleEventObserver() { // from class: ga1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                this.a.g(state, ma1Var, lifecycleOwner2, event);
            }
        }));
    }

    public final /* synthetic */ void f(ma1 ma1Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            l(ma1Var);
        }
    }

    public final /* synthetic */ void g(Lifecycle.State state, ma1 ma1Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.upTo(state)) {
            c(ma1Var);
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            l(ma1Var);
        } else if (event == Lifecycle.Event.downFrom(state)) {
            this.b.remove(ma1Var);
            this.a.run();
        }
    }

    public void h(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ma1) it.next()).c(menu, menuInflater);
        }
    }

    public void i(Menu menu) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ma1) it.next()).b(menu);
        }
    }

    public boolean j(MenuItem menuItem) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((ma1) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void k(Menu menu) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ma1) it.next()).d(menu);
        }
    }

    public void l(ma1 ma1Var) {
        this.b.remove(ma1Var);
        a aVar = (a) this.c.remove(ma1Var);
        if (aVar != null) {
            aVar.a();
        }
        this.a.run();
    }
}
