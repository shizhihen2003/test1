package defpackage;

import android.app.Activity;
import android.app.Fragment;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class cx1 extends Fragment {
    public final n2 a;
    public final fx1 b;
    public final Set c;
    public bx1 d;
    public cx1 e;
    public Fragment f;

    public class a implements fx1 {
        public a() {
        }

        @Override // defpackage.fx1
        public Set a() {
            Set<cx1> setB = cx1.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (cx1 cx1Var : setB) {
                if (cx1Var.e() != null) {
                    hashSet.add(cx1Var.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + cx1.this + "}";
        }
    }

    public cx1() {
        this(new n2());
    }

    public final void a(cx1 cx1Var) {
        this.c.add(cx1Var);
    }

    public Set b() {
        if (equals(this.e)) {
            return Collections.unmodifiableSet(this.c);
        }
        if (this.e == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (cx1 cx1Var : this.e.b()) {
            if (g(cx1Var.getParentFragment())) {
                hashSet.add(cx1Var);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public n2 c() {
        return this.a;
    }

    public final Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    public bx1 e() {
        return this.d;
    }

    public fx1 f() {
        return this.b;
    }

    public final boolean g(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    public final void h(Activity activity) {
        l();
        cx1 cx1VarQ = com.bumptech.glide.a.c(activity).k().q(activity);
        this.e = cx1VarQ;
        if (equals(cx1VarQ)) {
            return;
        }
        this.e.a(this);
    }

    public final void i(cx1 cx1Var) {
        this.c.remove(cx1Var);
    }

    public void j(Fragment fragment) {
        this.f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(bx1 bx1Var) {
        this.d = bx1Var;
    }

    public final void l() {
        cx1 cx1Var = this.e;
        if (cx1Var != null) {
            cx1Var.i(this);
            this.e = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    public cx1(n2 n2Var) {
        this.b = new a();
        this.c = new HashSet();
        this.a = n2Var;
    }
}
