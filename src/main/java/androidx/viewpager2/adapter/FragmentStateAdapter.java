package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import defpackage.q41;
import defpackage.qh0;
import defpackage.rn1;
import defpackage.tl2;
import defpackage.x62;
import defpackage.x8;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.h implements x62 {
    public final Lifecycle a;
    public final FragmentManager b;
    public FragmentMaxLifecycleEnforcer f;
    public final q41 c = new q41();
    public final q41 d = new q41();
    public final q41 e = new q41();
    public boolean g = false;
    public boolean h = false;

    public class FragmentMaxLifecycleEnforcer {
        public ViewPager2.i a;
        public RecyclerView.j b;
        public LifecycleEventObserver c;
        public ViewPager2 d;
        public long e = -1;

        public class a extends ViewPager2.i {
            public a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void onPageScrollStateChanged(int i) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void onPageSelected(int i) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }
        }

        public class b extends d {
            public b() {
                super(null);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.d, androidx.recyclerview.widget.RecyclerView.j
            public void onChanged() {
                FragmentMaxLifecycleEnforcer.this.d(true);
            }
        }

        public FragmentMaxLifecycleEnforcer() {
        }

        public final ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void b(RecyclerView recyclerView) {
            this.d = a(recyclerView);
            a aVar = new a();
            this.a = aVar;
            this.d.g(aVar);
            b bVar = new b();
            this.b = bVar;
            FragmentStateAdapter.this.registerAdapterDataObserver(bVar);
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.d(false);
                }
            };
            this.c = lifecycleEventObserver;
            FragmentStateAdapter.this.a.addObserver(lifecycleEventObserver);
        }

        public void c(RecyclerView recyclerView) {
            a(recyclerView).n(this.a);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.b);
            FragmentStateAdapter.this.a.removeObserver(this.c);
            this.d = null;
        }

        public void d(boolean z) {
            int currentItem;
            Fragment fragment;
            if (FragmentStateAdapter.this.u() || this.d.getScrollState() != 0 || FragmentStateAdapter.this.c.h() || FragmentStateAdapter.this.getItemCount() == 0 || (currentItem = this.d.getCurrentItem()) >= FragmentStateAdapter.this.getItemCount()) {
                return;
            }
            long itemId = FragmentStateAdapter.this.getItemId(currentItem);
            if ((itemId != this.e || z) && (fragment = (Fragment) FragmentStateAdapter.this.c.e(itemId)) != null && fragment.isAdded()) {
                this.e = itemId;
                k kVarO = FragmentStateAdapter.this.b.o();
                Fragment fragment2 = null;
                for (int i = 0; i < FragmentStateAdapter.this.c.m(); i++) {
                    long jI = FragmentStateAdapter.this.c.i(i);
                    Fragment fragment3 = (Fragment) FragmentStateAdapter.this.c.n(i);
                    if (fragment3.isAdded()) {
                        if (jI != this.e) {
                            kVarO.r(fragment3, Lifecycle.State.STARTED);
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.setMenuVisibility(jI == this.e);
                    }
                }
                if (fragment2 != null) {
                    kVarO.r(fragment2, Lifecycle.State.RESUMED);
                }
                if (kVarO.n()) {
                    return;
                }
                kVarO.i();
            }
        }
    }

    public class a implements View.OnLayoutChangeListener {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ qh0 b;

        public a(FrameLayout frameLayout, qh0 qh0Var) {
            this.a = frameLayout;
            this.b = qh0Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.a.getParent() != null) {
                this.a.removeOnLayoutChangeListener(this);
                FragmentStateAdapter.this.q(this.b);
            }
        }
    }

    public class b extends FragmentManager.k {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ FrameLayout b;

        public b(Fragment fragment, FrameLayout frameLayout) {
            this.a = fragment;
            this.b = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public void m(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.a) {
                fragmentManager.z1(this);
                FragmentStateAdapter.this.b(view, this.b);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.g = false;
            fragmentStateAdapter.g();
        }
    }

    public static abstract class d extends RecyclerView.j {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public FragmentStateAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.b = fragmentManager;
        this.a = lifecycle;
        super.setHasStableIds(true);
    }

    public static String e(String str, long j) {
        return str + j;
    }

    public static boolean i(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    public static long p(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    @Override // defpackage.x62
    public final void a(Parcelable parcelable) {
        if (!this.d.h() || !this.c.h()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (i(str, "f#")) {
                this.c.j(p(str, "f#"), this.b.r0(bundle, str));
            } else {
                if (!i(str, "s#")) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                long jP = p(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (c(jP)) {
                    this.d.j(jP, savedState);
                }
            }
        }
        if (this.c.h()) {
            return;
        }
        this.h = true;
        this.g = true;
        g();
        s();
    }

    public void b(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean c(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public abstract Fragment d(int i);

    public final void f(int i) {
        long itemId = getItemId(i);
        if (this.c.c(itemId)) {
            return;
        }
        Fragment fragmentD = d(i);
        fragmentD.setInitialSavedState((Fragment.SavedState) this.d.e(itemId));
        this.c.j(itemId, fragmentD);
    }

    public void g() {
        if (!this.h || u()) {
            return;
        }
        x8 x8Var = new x8();
        for (int i = 0; i < this.c.m(); i++) {
            long jI = this.c.i(i);
            if (!c(jI)) {
                x8Var.add(Long.valueOf(jI));
                this.e.k(jI);
            }
        }
        if (!this.g) {
            this.h = false;
            for (int i2 = 0; i2 < this.c.m(); i2++) {
                long jI2 = this.c.i(i2);
                if (!h(jI2)) {
                    x8Var.add(Long.valueOf(jI2));
                }
            }
        }
        Iterator it = x8Var.iterator();
        while (it.hasNext()) {
            r(((Long) it.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i) {
        return i;
    }

    public final boolean h(long j) {
        View view;
        if (this.e.c(j)) {
            return true;
        }
        Fragment fragment = (Fragment) this.c.e(j);
        return (fragment == null || (view = fragment.getView()) == null || view.getParent() == null) ? false : true;
    }

    public final Long j(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.e.m(); i2++) {
            if (((Integer) this.e.n(i2)).intValue() == i) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.e.i(i2));
            }
        }
        return lValueOf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(qh0 qh0Var, int i) {
        long itemId = qh0Var.getItemId();
        int id = qh0Var.c().getId();
        Long lJ = j(id);
        if (lJ != null && lJ.longValue() != itemId) {
            r(lJ.longValue());
            this.e.k(lJ.longValue());
        }
        this.e.j(itemId, Integer.valueOf(id));
        f(i);
        FrameLayout frameLayoutC = qh0Var.c();
        if (tl2.U(frameLayoutC)) {
            if (frameLayoutC.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayoutC.addOnLayoutChangeListener(new a(frameLayoutC, qh0Var));
        }
        g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final qh0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return qh0.b(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final boolean onFailedToRecycleView(qh0 qh0Var) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void onViewAttachedToWindow(qh0 qh0Var) {
        q(qh0Var);
        g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void onViewRecycled(qh0 qh0Var) {
        Long lJ = j(qh0Var.c().getId());
        if (lJ != null) {
            r(lJ.longValue());
            this.e.k(lJ.longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        rn1.a(this.f == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f.c(recyclerView);
        this.f = null;
    }

    public void q(final qh0 qh0Var) {
        Fragment fragment = (Fragment) this.c.e(qh0Var.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutC = qh0Var.c();
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.isAdded() && view == null) {
            t(fragment, frameLayoutC);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutC) {
                b(view, frameLayoutC);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            b(view, frameLayoutC);
            return;
        }
        if (u()) {
            if (this.b.H0()) {
                return;
            }
            this.a.addObserver(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (FragmentStateAdapter.this.u()) {
                        return;
                    }
                    lifecycleOwner.getLifecycle().removeObserver(this);
                    if (tl2.U(qh0Var.c())) {
                        FragmentStateAdapter.this.q(qh0Var);
                    }
                }
            });
            return;
        }
        t(fragment, frameLayoutC);
        this.b.o().d(fragment, "f" + qh0Var.getItemId()).r(fragment, Lifecycle.State.STARTED).i();
        this.f.d(false);
    }

    public final void r(long j) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.c.e(j);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!c(j)) {
            this.d.k(j);
        }
        if (!fragment.isAdded()) {
            this.c.k(j);
            return;
        }
        if (u()) {
            this.h = true;
            return;
        }
        if (fragment.isAdded() && c(j)) {
            this.d.j(j, this.b.q1(fragment));
        }
        this.b.o().o(fragment).i();
        this.c.k(j);
    }

    public final void s() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final c cVar = new c();
        this.a.addObserver(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(cVar);
                    lifecycleOwner.getLifecycle().removeObserver(this);
                }
            }
        });
        handler.postDelayed(cVar, RetrofitCreator.Config.DEFAULT_TIMEOUT);
    }

    @Override // defpackage.x62
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.c.m() + this.d.m());
        for (int i = 0; i < this.c.m(); i++) {
            long jI = this.c.i(i);
            Fragment fragment = (Fragment) this.c.e(jI);
            if (fragment != null && fragment.isAdded()) {
                this.b.h1(bundle, e("f#", jI), fragment);
            }
        }
        for (int i2 = 0; i2 < this.d.m(); i2++) {
            long jI2 = this.d.i(i2);
            if (c(jI2)) {
                bundle.putParcelable(e("s#", jI2), (Parcelable) this.d.e(jI2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public final void t(Fragment fragment, FrameLayout frameLayout) {
        this.b.i1(new b(fragment, frameLayout), false);
    }

    public boolean u() {
        return this.b.O0();
    }
}
