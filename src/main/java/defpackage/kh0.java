package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes.dex */
public final class kh0 {
    public static final kh0 a = new kh0();
    public static c b = c.d;

    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    public interface b {
    }

    public static final class c {
        public static final a c = new a(null);
        public static final c d = new c(q22.b(), null, l81.d());
        public final Set a;
        public final Map b;

        public static final class a {
            public a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public c(Set set, b bVar, Map map) {
            rt0.f(set, "flags");
            rt0.f(map, "allowedViolations");
            this.a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.b = linkedHashMap;
        }

        public final Set a() {
            return this.a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.b;
        }
    }

    public static final void d(String str, tn2 tn2Var) {
        rt0.f(tn2Var, "$violation");
        StringBuilder sb = new StringBuilder();
        sb.append("Policy violation with PENALTY_DEATH in ");
        sb.append(str);
        throw tn2Var;
    }

    public static final void f(Fragment fragment, String str) {
        rt0.f(fragment, "fragment");
        rt0.f(str, "previousFragmentId");
        ih0 ih0Var = new ih0(fragment, str);
        kh0 kh0Var = a;
        kh0Var.e(ih0Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_FRAGMENT_REUSE) && kh0Var.p(cVarB, fragment.getClass(), ih0Var.getClass())) {
            kh0Var.c(cVarB, ih0Var);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        rt0.f(fragment, "fragment");
        lh0 lh0Var = new lh0(fragment, viewGroup);
        kh0 kh0Var = a;
        kh0Var.e(lh0Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && kh0Var.p(cVarB, fragment.getClass(), lh0Var.getClass())) {
            kh0Var.c(cVarB, lh0Var);
        }
    }

    public static final void h(Fragment fragment) {
        rt0.f(fragment, "fragment");
        aj0 aj0Var = new aj0(fragment);
        kh0 kh0Var = a;
        kh0Var.e(aj0Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && kh0Var.p(cVarB, fragment.getClass(), aj0Var.getClass())) {
            kh0Var.c(cVarB, aj0Var);
        }
    }

    public static final void i(Fragment fragment) {
        rt0.f(fragment, "fragment");
        bj0 bj0Var = new bj0(fragment);
        kh0 kh0Var = a;
        kh0Var.e(bj0Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && kh0Var.p(cVarB, fragment.getClass(), bj0Var.getClass())) {
            kh0Var.c(cVarB, bj0Var);
        }
    }

    public static final void j(Fragment fragment) {
        rt0.f(fragment, "fragment");
        cj0 cj0Var = new cj0(fragment);
        kh0 kh0Var = a;
        kh0Var.e(cj0Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && kh0Var.p(cVarB, fragment.getClass(), cj0Var.getClass())) {
            kh0Var.c(cVarB, cj0Var);
        }
    }

    public static final void k(Fragment fragment) {
        rt0.f(fragment, "fragment");
        l22 l22Var = new l22(fragment);
        kh0 kh0Var = a;
        kh0Var.e(l22Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && kh0Var.p(cVarB, fragment.getClass(), l22Var.getClass())) {
            kh0Var.c(cVarB, l22Var);
        }
    }

    public static final void l(Fragment fragment, Fragment fragment2, int i) {
        rt0.f(fragment, "violatingFragment");
        rt0.f(fragment2, "targetFragment");
        m22 m22Var = new m22(fragment, fragment2, i);
        kh0 kh0Var = a;
        kh0Var.e(m22Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && kh0Var.p(cVarB, fragment.getClass(), m22Var.getClass())) {
            kh0Var.c(cVarB, m22Var);
        }
    }

    public static final void m(Fragment fragment, boolean z) {
        rt0.f(fragment, "fragment");
        n22 n22Var = new n22(fragment, z);
        kh0 kh0Var = a;
        kh0Var.e(n22Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && kh0Var.p(cVarB, fragment.getClass(), n22Var.getClass())) {
            kh0Var.c(cVarB, n22Var);
        }
    }

    public static final void n(Fragment fragment, ViewGroup viewGroup) {
        rt0.f(fragment, "fragment");
        rt0.f(viewGroup, "container");
        qq2 qq2Var = new qq2(fragment, viewGroup);
        kh0 kh0Var = a;
        kh0Var.e(qq2Var);
        c cVarB = kh0Var.b(fragment);
        if (cVarB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && kh0Var.p(cVarB, fragment.getClass(), qq2Var.getClass())) {
            kh0Var.c(cVarB, qq2Var);
        }
    }

    public final c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                rt0.e(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.B0() != null) {
                    c cVarB0 = parentFragmentManager.B0();
                    rt0.c(cVarB0);
                    return cVarB0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return b;
    }

    public final void c(c cVar, final tn2 tn2Var) {
        Fragment fragmentA = tn2Var.a();
        final String name = fragmentA.getClass().getName();
        if (cVar.a().contains(a.PENALTY_LOG)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Policy violation in ");
            sb.append(name);
        }
        cVar.b();
        if (cVar.a().contains(a.PENALTY_DEATH)) {
            o(fragmentA, new Runnable() { // from class: jh0
                @Override // java.lang.Runnable
                public final void run() {
                    kh0.d(name, tn2Var);
                }
            });
        }
    }

    public final void e(tn2 tn2Var) {
        if (FragmentManager.I0(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("StrictMode violation in ");
            sb.append(tn2Var.a().getClass().getName());
        }
    }

    public final void o(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerG = fragment.getParentFragmentManager().v0().g();
        rt0.e(handlerG, "fragment.parentFragmentManager.host.handler");
        if (rt0.a(handlerG.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerG.post(runnable);
        }
    }

    public final boolean p(c cVar, Class cls, Class cls2) {
        Set set = (Set) cVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (rt0.a(cls2.getSuperclass(), tn2.class) || !vt.x(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
