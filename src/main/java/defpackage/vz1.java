package defpackage;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;
import cn.leancloud.LCStatus;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class vz1 {
    public static final a d = new a(null);
    public final wz1 a;
    public final androidx.savedstate.a b;
    public boolean c;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final vz1 a(wz1 wz1Var) {
            rt0.f(wz1Var, LCStatus.ATTR_OWNER);
            return new vz1(wz1Var, null);
        }
    }

    public /* synthetic */ vz1(wz1 wz1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(wz1Var);
    }

    public static final vz1 a(wz1 wz1Var) {
        return d.a(wz1Var);
    }

    public final androidx.savedstate.a b() {
        return this.b;
    }

    public final void c() {
        Lifecycle lifecycle = this.a.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.addObserver(new Recreator(this.a));
        this.b.e(lifecycle);
        this.c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.c) {
            c();
        }
        Lifecycle lifecycle = this.a.getLifecycle();
        if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.getCurrentState()).toString());
    }

    public final void e(Bundle bundle) {
        rt0.f(bundle, "outBundle");
        this.b.g(bundle);
    }

    public vz1(wz1 wz1Var) {
        this.a = wz1Var;
        this.b = new androidx.savedstate.a();
    }
}
