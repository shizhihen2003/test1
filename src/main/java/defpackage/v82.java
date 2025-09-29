package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class v82 extends Fragment {
    public final n2 a;
    public final fx1 b;
    public final Set c;
    public v82 d;
    public bx1 e;
    public Fragment f;

    public class a implements fx1 {
        public a() {
        }

        @Override // defpackage.fx1
        public Set a() {
            Set<v82> setL = v82.this.l();
            HashSet hashSet = new HashSet(setL.size());
            for (v82 v82Var : setL) {
                if (v82Var.o() != null) {
                    hashSet.add(v82Var.o());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + v82.this + "}";
        }
    }

    public v82() {
        this(new n2());
    }

    public static FragmentManager q(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    public final void k(v82 v82Var) {
        this.c.add(v82Var);
    }

    public Set l() {
        v82 v82Var = this.d;
        if (v82Var == null) {
            return Collections.emptySet();
        }
        if (equals(v82Var)) {
            return Collections.unmodifiableSet(this.c);
        }
        HashSet hashSet = new HashSet();
        for (v82 v82Var2 : this.d.l()) {
            if (r(v82Var2.n())) {
                hashSet.add(v82Var2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public n2 m() {
        return this.a;
    }

    public final Fragment n() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    public bx1 o() {
        return this.e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerQ = q(this);
        if (fragmentManagerQ == null) {
            return;
        }
        try {
            s(getContext(), fragmentManagerQ);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.c();
        w();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
        w();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.e();
    }

    public fx1 p() {
        return this.b;
    }

    public final boolean r(Fragment fragment) {
        Fragment fragmentN = n();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentN)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    public final void s(Context context, FragmentManager fragmentManager) {
        w();
        v82 v82VarS = com.bumptech.glide.a.c(context).k().s(fragmentManager);
        this.d = v82VarS;
        if (equals(v82VarS)) {
            return;
        }
        this.d.k(this);
    }

    public final void t(v82 v82Var) {
        this.c.remove(v82Var);
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + n() + "}";
    }

    public void u(Fragment fragment) {
        FragmentManager fragmentManagerQ;
        this.f = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerQ = q(fragment)) == null) {
            return;
        }
        s(fragment.getContext(), fragmentManagerQ);
    }

    public void v(bx1 bx1Var) {
        this.e = bx1Var;
    }

    public final void w() {
        v82 v82Var = this.d;
        if (v82Var != null) {
            v82Var.t(this);
            this.d = null;
        }
    }

    public v82(n2 n2Var) {
        this.b = new a();
        this.c = new HashSet();
        this.a = n2Var;
    }
}
