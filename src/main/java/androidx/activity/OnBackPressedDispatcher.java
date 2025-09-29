package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import defpackage.ag;
import defpackage.dw;
import defpackage.kg1;
import defpackage.lo;
import defpackage.ng1;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;
    public dw c;
    public OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public final ArrayDeque b = new ArrayDeque();
    public boolean f = false;

    public class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, lo {
        public final Lifecycle a;
        public final kg1 b;
        public lo c;

        public LifecycleOnBackPressedCancellable(Lifecycle lifecycle, kg1 kg1Var) {
            this.a = lifecycle;
            this.b = kg1Var;
            lifecycle.addObserver(this);
        }

        @Override // defpackage.lo
        public void cancel() {
            this.a.removeObserver(this);
            this.b.e(this);
            lo loVar = this.c;
            if (loVar != null) {
                loVar.cancel();
                this.c = null;
            }
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.c = OnBackPressedDispatcher.this.c(this.b);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                lo loVar = this.c;
                if (loVar != null) {
                    loVar.cancel();
                }
            }
        }
    }

    public static class a {
        public static OnBackInvokedCallback a(Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new ng1(runnable);
        }

        public static void b(Object obj, int i, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public class b implements lo {
        public final kg1 a;

        public b(kg1 kg1Var) {
            this.a = kg1Var;
        }

        @Override // defpackage.lo
        public void cancel() {
            OnBackPressedDispatcher.this.b.remove(this.a);
            this.a.e(this);
            if (ag.c()) {
                this.a.g(null);
                OnBackPressedDispatcher.this.h();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.a = runnable;
        if (ag.c()) {
            this.c = new dw() { // from class: lg1
                @Override // defpackage.dw
                public final void accept(Object obj) {
                    this.a.e((Boolean) obj);
                }
            };
            this.d = a.a(new Runnable() { // from class: mg1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f();
                }
            });
        }
    }

    public void b(LifecycleOwner lifecycleOwner, kg1 kg1Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        kg1Var.a(new LifecycleOnBackPressedCancellable(lifecycle, kg1Var));
        if (ag.c()) {
            h();
            kg1Var.g(this.c);
        }
    }

    public lo c(kg1 kg1Var) {
        this.b.add(kg1Var);
        b bVar = new b(kg1Var);
        kg1Var.a(bVar);
        if (ag.c()) {
            h();
            kg1Var.g(this.c);
        }
        return bVar;
    }

    public boolean d() {
        Iterator itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            if (((kg1) itDescendingIterator.next()).c()) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void e(Boolean bool) {
        if (ag.c()) {
            h();
        }
    }

    public void f() {
        Iterator itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            kg1 kg1Var = (kg1) itDescendingIterator.next();
            if (kg1Var.c()) {
                kg1Var.b();
                return;
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void g(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.e = onBackInvokedDispatcher;
        h();
    }

    public void h() {
        boolean zD = d();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher != null) {
            if (zD && !this.f) {
                a.b(onBackInvokedDispatcher, 0, this.d);
                this.f = true;
            } else {
                if (zD || !this.f) {
                    return;
                }
                a.c(onBackInvokedDispatcher, this.d);
                this.f = false;
            }
        }
    }
}
