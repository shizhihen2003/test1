package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class jc extends n {
    public static final c t = new c(null);
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final ArrayList n = new ArrayList();
    public ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public Interpolator s = new DecelerateInterpolator();

    public static class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            rt0.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            rt0.f(animator, "animator");
        }
    }

    public static final class b {
        public RecyclerView.d0 a;
        public RecyclerView.d0 b;
        public int c;
        public int d;
        public int e;
        public int f;

        public b(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2) {
            this.a = d0Var;
            this.b = d0Var2;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final RecyclerView.d0 c() {
            return this.b;
        }

        public final RecyclerView.d0 d() {
            return this.a;
        }

        public final int e() {
            return this.e;
        }

        public final int f() {
            return this.f;
        }

        public final void g(RecyclerView.d0 d0Var) {
            this.b = d0Var;
        }

        public final void h(RecyclerView.d0 d0Var) {
            this.a = d0Var;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, int i, int i2, int i3, int i4) {
            this(d0Var, d0Var2);
            rt0.f(d0Var, "oldHolder");
            rt0.f(d0Var2, "newHolder");
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }
    }

    public static final class c {
        public c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final class d extends a {
        public RecyclerView.d0 a;
        public final /* synthetic */ jc b;

        public d(jc jcVar, RecyclerView.d0 d0Var) {
            rt0.f(d0Var, "viewHolder");
            this.b = jcVar;
            this.a = d0Var;
        }

        @Override // jc.a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            rt0.f(animator, "animator");
            View view = this.a.itemView;
            rt0.e(view, "viewHolder.itemView");
            dm2.a(view);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            rt0.f(animator, "animator");
            View view = this.a.itemView;
            rt0.e(view, "viewHolder.itemView");
            dm2.a(view);
            this.b.B(this.a);
            this.b.m0().remove(this.a);
            this.b.g0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            rt0.f(animator, "animator");
            this.b.C(this.a);
        }
    }

    public final class e extends a {
        public RecyclerView.d0 a;
        public final /* synthetic */ jc b;

        public e(jc jcVar, RecyclerView.d0 d0Var) {
            rt0.f(d0Var, "viewHolder");
            this.b = jcVar;
            this.a = d0Var;
        }

        @Override // jc.a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            rt0.f(animator, "animator");
            View view = this.a.itemView;
            rt0.e(view, "viewHolder.itemView");
            dm2.a(view);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            rt0.f(animator, "animator");
            View view = this.a.itemView;
            rt0.e(view, "viewHolder.itemView");
            dm2.a(view);
            this.b.H(this.a);
            this.b.o0().remove(this.a);
            this.b.g0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            rt0.f(animator, "animator");
            this.b.I(this.a);
        }
    }

    public static final class f {
        public RecyclerView.d0 a;
        public int b;
        public int c;
        public int d;
        public int e;

        public f(RecyclerView.d0 d0Var, int i, int i2, int i3, int i4) {
            rt0.f(d0Var, "holder");
            this.a = d0Var;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final RecyclerView.d0 c() {
            return this.a;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            return this.e;
        }
    }

    public static final class g extends a {
        public final /* synthetic */ b b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public g(b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.b = bVar;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            rt0.f(animator, "animator");
            this.c.setListener(null);
            this.d.setAlpha(1.0f);
            this.d.setTranslationX(0.0f);
            this.d.setTranslationY(0.0f);
            jc.this.D(this.b.d(), true);
            if (this.b.d() != null) {
                ArrayList arrayList = jc.this.r;
                RecyclerView.d0 d0VarD = this.b.d();
                rt0.c(d0VarD);
                arrayList.remove(d0VarD);
            }
            jc.this.g0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            rt0.f(animator, "animator");
            jc.this.E(this.b.d(), true);
        }
    }

    public static final class h extends a {
        public final /* synthetic */ b b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public h(b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.b = bVar;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            rt0.f(animator, "animator");
            this.c.setListener(null);
            this.d.setAlpha(1.0f);
            this.d.setTranslationX(0.0f);
            this.d.setTranslationY(0.0f);
            jc.this.D(this.b.c(), false);
            if (this.b.c() != null) {
                ArrayList arrayList = jc.this.r;
                RecyclerView.d0 d0VarC = this.b.c();
                rt0.c(d0VarC);
                arrayList.remove(d0VarC);
            }
            jc.this.g0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            rt0.f(animator, "animator");
            jc.this.E(this.b.c(), false);
        }
    }

    public static final class i extends a {
        public final /* synthetic */ RecyclerView.d0 b;
        public final /* synthetic */ int c;
        public final /* synthetic */ View d;
        public final /* synthetic */ int e;
        public final /* synthetic */ ViewPropertyAnimator f;

        public i(RecyclerView.d0 d0Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.b = d0Var;
            this.c = i;
            this.d = view;
            this.e = i2;
            this.f = viewPropertyAnimator;
        }

        @Override // jc.a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            rt0.f(animator, "animator");
            if (this.c != 0) {
                this.d.setTranslationX(0.0f);
            }
            if (this.e != 0) {
                this.d.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            rt0.f(animator, "animator");
            this.f.setListener(null);
            jc.this.F(this.b);
            jc.this.p.remove(this.b);
            jc.this.g0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            rt0.f(animator, "animator");
            jc.this.G(this.b);
        }
    }

    public static final class j implements Runnable {
        public final /* synthetic */ ArrayList b;

        public j(ArrayList arrayList) {
            this.b = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (jc.this.l.remove(this.b)) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    RecyclerView.d0 d0Var = (RecyclerView.d0) it.next();
                    jc jcVar = jc.this;
                    rt0.e(d0Var, "holder");
                    jcVar.h0(d0Var);
                }
                this.b.clear();
            }
        }
    }

    public static final class k implements Runnable {
        public final /* synthetic */ ArrayList b;

        public k(ArrayList arrayList) {
            this.b = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (jc.this.n.remove(this.b)) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    jc jcVar = jc.this;
                    rt0.e(bVar, "change");
                    jcVar.c0(bVar);
                }
                this.b.clear();
            }
        }
    }

    public static final class l implements Runnable {
        public final /* synthetic */ ArrayList b;

        public l(ArrayList arrayList) {
            this.b = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (jc.this.m.remove(this.b)) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    jc.this.d0(fVar.c(), fVar.a(), fVar.b(), fVar.d(), fVar.e());
                }
                this.b.clear();
            }
        }
    }

    public jc() {
        R(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(RecyclerView.d0 d0Var, int i2, int i3, int i4, int i5) {
        View view = d0Var.itemView;
        rt0.e(view, "holder.itemView");
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        this.p.add(d0Var);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new i(d0Var, i6, view, i7, viewPropertyAnimatorAnimate)).start();
    }

    private final void f0(List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((RecyclerView.d0) list.get(size)).itemView.animate().cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0() {
        if (p()) {
            return;
        }
        i();
    }

    private final void j0(List list, RecyclerView.d0 d0Var) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            b bVar = (b) list.get(size);
            if (l0(bVar, d0Var) && bVar.d() == null && bVar.c() == null) {
                list.remove(bVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.n
    public boolean A(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        j(d0Var);
        s0(d0Var);
        this.h.add(d0Var);
        return true;
    }

    public abstract void b0(RecyclerView.d0 d0Var);

    public final void c0(b bVar) {
        RecyclerView.d0 d0VarD = bVar.d();
        View view = d0VarD != null ? d0VarD.itemView : null;
        RecyclerView.d0 d0VarC = bVar.c();
        View view2 = d0VarC != null ? d0VarC.itemView : null;
        if (view != null) {
            if (bVar.d() != null) {
                ArrayList arrayList = this.r;
                RecyclerView.d0 d0VarD2 = bVar.d();
                rt0.c(d0VarD2);
                arrayList.add(d0VarD2);
            }
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            duration.translationX(bVar.e() - bVar.a());
            duration.translationY(bVar.f() - bVar.b());
            duration.alpha(0.0f).setListener(new g(bVar, duration, view)).start();
        }
        if (view2 != null) {
            if (bVar.c() != null) {
                ArrayList arrayList2 = this.r;
                RecyclerView.d0 d0VarC2 = bVar.c();
                rt0.c(d0VarC2);
                arrayList2.add(d0VarC2);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(bVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public abstract void e0(RecyclerView.d0 d0Var);

    public final void h0(RecyclerView.d0 d0Var) {
        b0(d0Var);
        this.o.add(d0Var);
    }

    public final void i0(RecyclerView.d0 d0Var) {
        e0(d0Var);
        this.q.add(d0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "item");
        View view = d0Var.itemView;
        rt0.e(view, "item.itemView");
        view.animate().cancel();
        int size = this.j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            Object obj = this.j.get(size);
            rt0.e(obj, "pendingMoves[i]");
            if (((f) obj).c() == d0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                F(d0Var);
                this.j.remove(size);
            }
        }
        j0(this.k, d0Var);
        if (this.h.remove(d0Var)) {
            View view2 = d0Var.itemView;
            rt0.e(view2, "item.itemView");
            dm2.a(view2);
            H(d0Var);
        }
        if (this.i.remove(d0Var)) {
            View view3 = d0Var.itemView;
            rt0.e(view3, "item.itemView");
            dm2.a(view3);
            B(d0Var);
        }
        int size2 = this.n.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            Object obj2 = this.n.get(size2);
            rt0.e(obj2, "changesList[i]");
            ArrayList arrayList = (ArrayList) obj2;
            j0(arrayList, d0Var);
            if (arrayList.isEmpty()) {
                this.n.remove(size2);
            }
        }
        int size3 = this.m.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            Object obj3 = this.m.get(size3);
            rt0.e(obj3, "movesList[i]");
            ArrayList arrayList2 = (ArrayList) obj3;
            int size4 = arrayList2.size();
            while (true) {
                size4--;
                if (size4 >= 0) {
                    Object obj4 = arrayList2.get(size4);
                    rt0.e(obj4, "moves[j]");
                    if (((f) obj4).c() == d0Var) {
                        view.setTranslationY(0.0f);
                        view.setTranslationX(0.0f);
                        F(d0Var);
                        arrayList2.remove(size4);
                        if (arrayList2.isEmpty()) {
                            this.m.remove(size3);
                        }
                    }
                }
            }
        }
        int size5 = this.l.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                this.q.remove(d0Var);
                this.o.remove(d0Var);
                this.r.remove(d0Var);
                this.p.remove(d0Var);
                g0();
                return;
            }
            Object obj5 = this.l.get(size5);
            rt0.e(obj5, "additionsList[i]");
            ArrayList arrayList3 = (ArrayList) obj5;
            if (arrayList3.remove(d0Var)) {
                View view4 = d0Var.itemView;
                rt0.e(view4, "item.itemView");
                dm2.a(view4);
                B(d0Var);
                if (arrayList3.isEmpty()) {
                    this.l.remove(size5);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            Object obj = this.j.get(size);
            rt0.e(obj, "pendingMoves[i]");
            f fVar = (f) obj;
            View view = fVar.c().itemView;
            rt0.e(view, "item.holder.itemView");
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            F(fVar.c());
            this.j.remove(size);
        }
        for (int size2 = this.h.size() - 1; size2 >= 0; size2--) {
            Object obj2 = this.h.get(size2);
            rt0.e(obj2, "pendingRemovals[i]");
            H((RecyclerView.d0) obj2);
            this.h.remove(size2);
        }
        int size3 = this.i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            Object obj3 = this.i.get(size3);
            rt0.e(obj3, "pendingAdditions[i]");
            RecyclerView.d0 d0Var = (RecyclerView.d0) obj3;
            View view2 = d0Var.itemView;
            rt0.e(view2, "item.itemView");
            dm2.a(view2);
            B(d0Var);
            this.i.remove(size3);
        }
        for (int size4 = this.k.size() - 1; size4 >= 0; size4--) {
            Object obj4 = this.k.get(size4);
            rt0.e(obj4, "pendingChanges[i]");
            k0((b) obj4);
        }
        this.k.clear();
        if (p()) {
            for (int size5 = this.m.size() - 1; size5 >= 0; size5--) {
                Object obj5 = this.m.get(size5);
                rt0.e(obj5, "movesList[i]");
                ArrayList arrayList = (ArrayList) obj5;
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    Object obj6 = arrayList.get(size6);
                    rt0.e(obj6, "moves[j]");
                    f fVar2 = (f) obj6;
                    View view3 = fVar2.c().itemView;
                    rt0.e(view3, "item.itemView");
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    F(fVar2.c());
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.l.size() - 1; size7 >= 0; size7--) {
                Object obj7 = this.l.get(size7);
                rt0.e(obj7, "additionsList[i]");
                ArrayList arrayList2 = (ArrayList) obj7;
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    Object obj8 = arrayList2.get(size8);
                    rt0.e(obj8, "additions[j]");
                    RecyclerView.d0 d0Var2 = (RecyclerView.d0) obj8;
                    View view4 = d0Var2.itemView;
                    rt0.e(view4, "item.itemView");
                    view4.setAlpha(1.0f);
                    B(d0Var2);
                    if (size8 < arrayList2.size()) {
                        arrayList2.remove(size8);
                    }
                    if (arrayList2.isEmpty()) {
                        this.l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.n.size() - 1; size9 >= 0; size9--) {
                Object obj9 = this.n.get(size9);
                rt0.e(obj9, "changesList[i]");
                ArrayList arrayList3 = (ArrayList) obj9;
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    Object obj10 = arrayList3.get(size10);
                    rt0.e(obj10, "changes[j]");
                    k0((b) obj10);
                    if (arrayList3.isEmpty()) {
                        this.n.remove(arrayList3);
                    }
                }
            }
            f0(this.q);
            f0(this.p);
            f0(this.o);
            f0(this.r);
            i();
        }
    }

    public final void k0(b bVar) {
        if (bVar.d() != null) {
            l0(bVar, bVar.d());
        }
        if (bVar.c() != null) {
            l0(bVar, bVar.c());
        }
    }

    public final boolean l0(b bVar, RecyclerView.d0 d0Var) {
        boolean z = false;
        if (bVar.c() == d0Var) {
            bVar.g(null);
        } else {
            if (bVar.d() != d0Var) {
                return false;
            }
            bVar.h(null);
            z = true;
        }
        rt0.c(d0Var);
        View view = d0Var.itemView;
        rt0.e(view, "item!!.itemView");
        view.setAlpha(1.0f);
        View view2 = d0Var.itemView;
        rt0.e(view2, "item.itemView");
        view2.setTranslationX(0.0f);
        View view3 = d0Var.itemView;
        rt0.e(view3, "item.itemView");
        view3.setTranslationY(0.0f);
        D(d0Var, z);
        return true;
    }

    public final ArrayList m0() {
        return this.o;
    }

    public final long n0(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        return Math.abs((d0Var.getAdapterPosition() * l()) / 4);
    }

    public final ArrayList o0() {
        return this.q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return (this.i.isEmpty() ^ true) || (this.k.isEmpty() ^ true) || (this.j.isEmpty() ^ true) || (this.h.isEmpty() ^ true) || (this.p.isEmpty() ^ true) || (this.q.isEmpty() ^ true) || (this.o.isEmpty() ^ true) || (this.r.isEmpty() ^ true) || (this.m.isEmpty() ^ true) || (this.l.isEmpty() ^ true) || (this.n.isEmpty() ^ true);
    }

    public final long p0(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        return Math.abs((d0Var.getOldPosition() * o()) / 4);
    }

    public final void q0(RecyclerView.d0 d0Var) {
        View view = d0Var.itemView;
        rt0.e(view, "holder.itemView");
        dm2.a(view);
        r0(d0Var);
    }

    public abstract void r0(RecyclerView.d0 d0Var);

    public final void s0(RecyclerView.d0 d0Var) {
        View view = d0Var.itemView;
        rt0.e(view, "holder.itemView");
        dm2.a(view);
        t0(d0Var);
    }

    public void t0(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void v() {
        boolean z = !this.h.isEmpty();
        boolean z2 = !this.j.isEmpty();
        boolean z3 = !this.k.isEmpty();
        boolean z4 = !this.i.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                RecyclerView.d0 d0Var = (RecyclerView.d0) it.next();
                rt0.e(d0Var, "holder");
                i0(d0Var);
            }
            this.h.clear();
            if (z2) {
                ArrayList arrayList = new ArrayList(this.j);
                this.m.add(arrayList);
                this.j.clear();
                l lVar = new l(arrayList);
                if (z) {
                    View view = ((f) arrayList.get(0)).c().itemView;
                    rt0.e(view, "moves[0].holder.itemView");
                    view.postOnAnimationDelayed(lVar, o());
                } else {
                    lVar.run();
                }
            }
            if (z3) {
                ArrayList arrayList2 = new ArrayList(this.k);
                this.n.add(arrayList2);
                this.k.clear();
                k kVar = new k(arrayList2);
                if (z) {
                    RecyclerView.d0 d0VarD = ((b) arrayList2.get(0)).d();
                    rt0.c(d0VarD);
                    d0VarD.itemView.postOnAnimationDelayed(kVar, o());
                } else {
                    kVar.run();
                }
            }
            if (z4) {
                ArrayList arrayList3 = new ArrayList(this.i);
                this.l.add(arrayList3);
                this.i.clear();
                j jVar = new j(arrayList3);
                if (!z && !z2 && !z3) {
                    jVar.run();
                    return;
                }
                long jO = (z ? o() : 0L) + xr1.d(z2 ? n() : 0L, z3 ? m() : 0L);
                View view2 = ((RecyclerView.d0) arrayList3.get(0)).itemView;
                rt0.e(view2, "additions[0].itemView");
                view2.postOnAnimationDelayed(jVar, jO);
            }
        }
    }

    @Override // androidx.recyclerview.widget.n
    public boolean x(RecyclerView.d0 d0Var) {
        rt0.f(d0Var, "holder");
        j(d0Var);
        q0(d0Var);
        this.i.add(d0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean y(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, int i2, int i3, int i4, int i5) {
        rt0.f(d0Var, "oldHolder");
        rt0.f(d0Var2, "newHolder");
        if (d0Var == d0Var2) {
            return z(d0Var, i2, i3, i4, i5);
        }
        View view = d0Var.itemView;
        rt0.e(view, "oldHolder.itemView");
        float translationX = view.getTranslationX();
        View view2 = d0Var.itemView;
        rt0.e(view2, "oldHolder.itemView");
        float translationY = view2.getTranslationY();
        View view3 = d0Var.itemView;
        rt0.e(view3, "oldHolder.itemView");
        float alpha = view3.getAlpha();
        j(d0Var);
        int i6 = (int) ((i4 - i2) - translationX);
        View view4 = d0Var.itemView;
        rt0.e(view4, "oldHolder.itemView");
        view4.setTranslationX(translationX);
        View view5 = d0Var.itemView;
        rt0.e(view5, "oldHolder.itemView");
        view5.setTranslationY(translationY);
        View view6 = d0Var.itemView;
        rt0.e(view6, "oldHolder.itemView");
        view6.setAlpha(alpha);
        j(d0Var2);
        View view7 = d0Var2.itemView;
        rt0.e(view7, "newHolder.itemView");
        view7.setTranslationX(-i6);
        View view8 = d0Var2.itemView;
        rt0.e(view8, "newHolder.itemView");
        view8.setTranslationY(-((int) ((i5 - i3) - translationY)));
        View view9 = d0Var2.itemView;
        rt0.e(view9, "newHolder.itemView");
        view9.setAlpha(0.0f);
        this.k.add(new b(d0Var, d0Var2, i2, i3, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean z(RecyclerView.d0 d0Var, int i2, int i3, int i4, int i5) {
        rt0.f(d0Var, "holder");
        View view = d0Var.itemView;
        rt0.e(view, "holder.itemView");
        View view2 = d0Var.itemView;
        rt0.e(view2, "holder.itemView");
        int translationX = i2 + ((int) view2.getTranslationX());
        View view3 = d0Var.itemView;
        rt0.e(view3, "holder.itemView");
        int translationY = i3 + ((int) view3.getTranslationY());
        j(d0Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            F(d0Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.j.add(new f(d0Var, translationX, translationY, i4, i5));
        return true;
    }
}
