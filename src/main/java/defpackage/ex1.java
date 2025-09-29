package defpackage;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.k;
import com.bumptech.glide.b;
import com.bumptech.glide.d;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class ex1 implements Handler.Callback {
    public static final b j = new a();
    public volatile bx1 a;
    public final Handler d;
    public final b e;
    public final sh0 i;
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public final q8 f = new q8();
    public final q8 g = new q8();
    public final Bundle h = new Bundle();

    public class a implements b {
        @Override // ex1.b
        public bx1 a(com.bumptech.glide.a aVar, n11 n11Var, fx1 fx1Var, Context context) {
            return new bx1(aVar, n11Var, fx1Var, context);
        }
    }

    public interface b {
        bx1 a(com.bumptech.glide.a aVar, n11 n11Var, fx1 fx1Var, Context context);
    }

    public ex1(b bVar, d dVar) {
        this.e = bVar == null ? j : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.i = b(dVar);
    }

    public static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    public static sh0 b(d dVar) {
        return (il0.h && il0.g) ? dVar.a(b.e.class) ? new ne0() : new oe0() : new b50();
    }

    public static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void f(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                f(fragment.getChildFragmentManager().u0(), map);
            }
        }
    }

    public static boolean u(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public final void d(FragmentManager fragmentManager, q8 q8Var) {
        if (Build.VERSION.SDK_INT < 26) {
            e(fragmentManager, q8Var);
            return;
        }
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                q8Var.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager(), q8Var);
            }
        }
    }

    public final void e(FragmentManager fragmentManager, q8 q8Var) {
        android.app.Fragment fragment;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            this.h.putInt("key", i);
            try {
                fragment = fragmentManager.getFragment(this.h, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                q8Var.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager(), q8Var);
            }
            i = i2;
        }
    }

    public final android.app.Fragment g(View view, Activity activity) {
        this.g.clear();
        d(activity.getFragmentManager(), this.g);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (android.app.Fragment) this.g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.g.clear();
        return fragment;
    }

    public final Fragment h(View view, FragmentActivity fragmentActivity) {
        this.f.clear();
        f(fragmentActivity.getSupportFragmentManager().u0(), this.f);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f.clear();
        return fragment;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        FragmentManager fragmentManager;
        FragmentManager fragmentManager2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i = message.what;
        Object objRemove = null;
        if (i == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            if (w(fragmentManager3, z3)) {
                objRemove = this.b.remove(fragmentManager3);
                fragmentManager2 = fragmentManager3;
                z2 = true;
                fragmentManager = fragmentManager2;
            }
            fragmentManager = null;
            z2 = true;
            z = false;
        } else if (i != 2) {
            z = false;
            fragmentManager = null;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            if (x(fragmentManager4, z3)) {
                objRemove = this.c.remove(fragmentManager4);
                fragmentManager2 = fragmentManager4;
                z2 = true;
                fragmentManager = fragmentManager2;
            }
            fragmentManager = null;
            z2 = true;
            z = false;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && objRemove == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to remove expected request manager fragment, manager: ");
            sb.append(fragmentManager);
        }
        return z2;
    }

    public final bx1 i(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        cx1 cx1VarR = r(fragmentManager, fragment);
        bx1 bx1VarE = cx1VarR.e();
        if (bx1VarE == null) {
            bx1VarE = this.e.a(com.bumptech.glide.a.c(context), cx1VarR.c(), cx1VarR.f(), context);
            if (z) {
                bx1VarE.onStart();
            }
            cx1VarR.k(bx1VarE);
        }
        return bx1VarE;
    }

    public bx1 j(Activity activity) {
        if (ck2.r()) {
            return l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return o((FragmentActivity) activity);
        }
        a(activity);
        this.i.a(activity);
        return i(activity, activity.getFragmentManager(), null, u(activity));
    }

    public bx1 k(android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (ck2.r()) {
            return l(fragment.getActivity().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.i.a(fragment.getActivity());
        }
        return i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    public bx1 l(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (ck2.s() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return o((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return j((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return l(contextWrapper.getBaseContext());
                }
            }
        }
        return p(context);
    }

    public bx1 m(View view) {
        if (ck2.r()) {
            return l(view.getContext().getApplicationContext());
        }
        qn1.d(view);
        qn1.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == null) {
            return l(view.getContext().getApplicationContext());
        }
        if (!(activityC instanceof FragmentActivity)) {
            android.app.Fragment fragmentG = g(view, activityC);
            return fragmentG == null ? j(activityC) : k(fragmentG);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activityC;
        Fragment fragmentH = h(view, fragmentActivity);
        return fragmentH != null ? n(fragmentH) : o(fragmentActivity);
    }

    public bx1 n(Fragment fragment) {
        qn1.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (ck2.r()) {
            return l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.i.a(fragment.getActivity());
        }
        return v(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    public bx1 o(FragmentActivity fragmentActivity) {
        if (ck2.r()) {
            return l(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        this.i.a(fragmentActivity);
        return v(fragmentActivity, fragmentActivity.getSupportFragmentManager(), null, u(fragmentActivity));
    }

    public final bx1 p(Context context) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = this.e.a(com.bumptech.glide.a.c(context.getApplicationContext()), new c8(), new t80(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.a;
    }

    public cx1 q(Activity activity) {
        return r(activity.getFragmentManager(), null);
    }

    public final cx1 r(FragmentManager fragmentManager, android.app.Fragment fragment) {
        cx1 cx1Var = (cx1) this.b.get(fragmentManager);
        if (cx1Var != null) {
            return cx1Var;
        }
        cx1 cx1Var2 = (cx1) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (cx1Var2 == null) {
            cx1Var2 = new cx1();
            cx1Var2.j(fragment);
            this.b.put(fragmentManager, cx1Var2);
            fragmentManager.beginTransaction().add(cx1Var2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return cx1Var2;
    }

    public v82 s(androidx.fragment.app.FragmentManager fragmentManager) {
        return t(fragmentManager, null);
    }

    public final v82 t(androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment) {
        v82 v82Var = (v82) this.c.get(fragmentManager);
        if (v82Var != null) {
            return v82Var;
        }
        v82 v82Var2 = (v82) fragmentManager.i0("com.bumptech.glide.manager");
        if (v82Var2 == null) {
            v82Var2 = new v82();
            v82Var2.u(fragment);
            this.c.put(fragmentManager, v82Var2);
            fragmentManager.o().d(v82Var2, "com.bumptech.glide.manager").h();
            this.d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return v82Var2;
    }

    public final bx1 v(Context context, androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment, boolean z) {
        v82 v82VarT = t(fragmentManager, fragment);
        bx1 bx1VarO = v82VarT.o();
        if (bx1VarO == null) {
            bx1VarO = this.e.a(com.bumptech.glide.a.c(context), v82VarT.m(), v82VarT.p(), context);
            if (z) {
                bx1VarO.onStart();
            }
            v82VarT.v(bx1VarO);
        }
        return bx1VarO;
    }

    public final boolean w(FragmentManager fragmentManager, boolean z) {
        cx1 cx1Var = (cx1) this.b.get(fragmentManager);
        cx1 cx1Var2 = (cx1) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (cx1Var2 == cx1Var) {
            return true;
        }
        if (cx1Var2 != null && cx1Var2.e() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + cx1Var2 + " New: " + cx1Var);
        }
        if (z || fragmentManager.isDestroyed()) {
            if (Log.isLoggable("RMRetriever", 5)) {
                fragmentManager.isDestroyed();
            }
            cx1Var.c().c();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(cx1Var, "com.bumptech.glide.manager");
        if (cx1Var2 != null) {
            fragmentTransactionAdd.remove(cx1Var2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        return false;
    }

    public final boolean x(androidx.fragment.app.FragmentManager fragmentManager, boolean z) {
        v82 v82Var = (v82) this.c.get(fragmentManager);
        v82 v82Var2 = (v82) fragmentManager.i0("com.bumptech.glide.manager");
        if (v82Var2 == v82Var) {
            return true;
        }
        if (v82Var2 != null && v82Var2.o() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + v82Var2 + " New: " + v82Var);
        }
        if (z || fragmentManager.H0()) {
            fragmentManager.H0();
            v82Var.m().c();
            return true;
        }
        k kVarD = fragmentManager.o().d(v82Var, "com.bumptech.glide.manager");
        if (v82Var2 != null) {
            kVarD.o(v82Var2);
        }
        kVarD.j();
        this.d.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        return false;
    }
}
