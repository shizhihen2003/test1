package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.d;
import androidx.fragment.app.m;
import defpackage.mh0;
import defpackage.oh0;
import defpackage.q8;
import defpackage.rn1;
import defpackage.ro;
import defpackage.tl2;
import defpackage.xl2;
import defpackage.zh1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class b extends androidx.fragment.app.m {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m.e.c.values().length];
            a = iArr;
            try {
                iArr[m.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[m.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[m.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[m.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$b, reason: collision with other inner class name */
    public class RunnableC0023b implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ m.e b;

        public RunnableC0023b(List list, m.e eVar) {
            this.a = list;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.contains(this.b)) {
                this.a.remove(this.b);
                b.this.s(this.b);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ View b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ m.e d;
        public final /* synthetic */ k e;

        public c(ViewGroup viewGroup, View view, boolean z, m.e eVar, k kVar) {
            this.a = viewGroup;
            this.b = view;
            this.c = z;
            this.d = eVar;
            this.e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.endViewTransition(this.b);
            if (this.c) {
                this.d.e().a(this.b);
            }
            this.e.a();
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animator from operation ");
                sb.append(this.d);
                sb.append(" has ended.");
            }
        }
    }

    public class d implements ro.b {
        public final /* synthetic */ Animator a;
        public final /* synthetic */ m.e b;

        public d(Animator animator, m.e eVar) {
            this.a = animator;
            this.b = eVar;
        }

        @Override // ro.b
        public void a() {
            this.a.end();
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animator from operation ");
                sb.append(this.b);
                sb.append(" has been canceled.");
            }
        }
    }

    public class e implements Animation.AnimationListener {
        public final /* synthetic */ m.e a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ View c;
        public final /* synthetic */ k d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.b.endViewTransition(eVar.c);
                e.this.d.a();
            }
        }

        public e(m.e eVar, ViewGroup viewGroup, View view, k kVar) {
            this.a = eVar;
            this.b = viewGroup;
            this.c = view;
            this.d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.b.post(new a());
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animation from operation ");
                sb.append(this.a);
                sb.append(" has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animation from operation ");
                sb.append(this.a);
                sb.append(" has reached onAnimationStart.");
            }
        }
    }

    public class f implements ro.b {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ k c;
        public final /* synthetic */ m.e d;

        public f(View view, ViewGroup viewGroup, k kVar, m.e eVar) {
            this.a = view;
            this.b = viewGroup;
            this.c = kVar;
            this.d = eVar;
        }

        @Override // ro.b
        public void a() {
            this.a.clearAnimation();
            this.b.endViewTransition(this.a);
            this.c.a();
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animation from operation ");
                sb.append(this.d);
                sb.append(" has been cancelled.");
            }
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ m.e a;
        public final /* synthetic */ m.e b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ q8 d;

        public g(m.e eVar, m.e eVar2, boolean z, q8 q8Var) {
            this.a = eVar;
            this.b = eVar2;
            this.c = z;
            this.d = q8Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            mh0.a(this.a.f(), this.b.f(), this.c, this.d, false);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ oh0 a;
        public final /* synthetic */ View b;
        public final /* synthetic */ Rect c;

        public h(oh0 oh0Var, View view, Rect rect) {
            this.a = oh0Var;
            this.b = view;
            this.c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.h(this.b, this.c);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ ArrayList a;

        public i(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            mh0.d(this.a, 4);
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ m a;
        public final /* synthetic */ m.e b;

        public j(m mVar, m.e eVar) {
            this.a = mVar;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
            if (FragmentManager.I0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Transition for operation ");
                sb.append(this.b);
                sb.append("has completed");
            }
        }
    }

    public static class k extends l {
        public boolean c;
        public boolean d;
        public d.a e;

        public k(m.e eVar, ro roVar, boolean z) {
            super(eVar, roVar);
            this.d = false;
            this.c = z;
        }

        public d.a e(Context context) throws Resources.NotFoundException {
            if (this.d) {
                return this.e;
            }
            d.a aVarB = androidx.fragment.app.d.b(context, b().f(), b().e() == m.e.c.VISIBLE, this.c);
            this.e = aVarB;
            this.d = true;
            return aVarB;
        }
    }

    public static class l {
        public final m.e a;
        public final ro b;

        public l(m.e eVar, ro roVar) {
            this.a = eVar;
            this.b = roVar;
        }

        public void a() {
            this.a.d(this.b);
        }

        public m.e b() {
            return this.a;
        }

        public ro c() {
            return this.b;
        }

        public boolean d() {
            m.e.c cVar;
            m.e.c cVarC = m.e.c.c(this.a.f().mView);
            m.e.c cVarE = this.a.e();
            return cVarC == cVarE || !(cVarC == (cVar = m.e.c.VISIBLE) || cVarE == cVar);
        }
    }

    public static class m extends l {
        public final Object c;
        public final boolean d;
        public final Object e;

        public m(m.e eVar, ro roVar, boolean z, boolean z2) {
            super(eVar, roVar);
            if (eVar.e() == m.e.c.VISIBLE) {
                this.c = z ? eVar.f().getReenterTransition() : eVar.f().getEnterTransition();
                this.d = z ? eVar.f().getAllowReturnTransitionOverlap() : eVar.f().getAllowEnterTransitionOverlap();
            } else {
                this.c = z ? eVar.f().getReturnTransition() : eVar.f().getExitTransition();
                this.d = true;
            }
            if (!z2) {
                this.e = null;
            } else if (z) {
                this.e = eVar.f().getSharedElementReturnTransition();
            } else {
                this.e = eVar.f().getSharedElementEnterTransition();
            }
        }

        public oh0 e() {
            oh0 oh0VarF = f(this.c);
            oh0 oh0VarF2 = f(this.e);
            if (oh0VarF == null || oh0VarF2 == null || oh0VarF == oh0VarF2) {
                return oh0VarF != null ? oh0VarF : oh0VarF2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.c + " which uses a different Transition  type than its shared element transition " + this.e);
        }

        public final oh0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            oh0 oh0Var = mh0.a;
            if (oh0Var != null && oh0Var.e(obj)) {
                return oh0Var;
            }
            oh0 oh0Var2 = mh0.b;
            if (oh0Var2 != null && oh0Var2.e(obj)) {
                return oh0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        public Object g() {
            return this.e;
        }

        public Object h() {
            return this.c;
        }

        public boolean i() {
            return this.e != null;
        }

        public boolean j() {
            return this.d;
        }
    }

    public b(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    @Override // androidx.fragment.app.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(java.util.List r13, boolean r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.b.f(java.util.List, boolean):void");
    }

    public void s(m.e eVar) {
        eVar.e().a(eVar.f().mView);
    }

    public void t(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (xl2.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    public void u(Map map, View view) {
        String strK = tl2.K(view);
        if (strK != null) {
            map.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    public void v(q8 q8Var, Collection collection) {
        Iterator it = q8Var.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(tl2.K((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }

    public final void w(List list, List list2, boolean z, Map map) throws Resources.NotFoundException {
        int i2;
        boolean z2;
        int i3;
        m.e eVar;
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z3 = false;
        while (true) {
            i2 = 2;
            if (!it.hasNext()) {
                break;
            }
            k kVar = (k) it.next();
            if (kVar.d()) {
                kVar.a();
            } else {
                d.a aVarE = kVar.e(context);
                if (aVarE == null) {
                    kVar.a();
                } else {
                    Animator animator = aVarE.b;
                    if (animator == null) {
                        arrayList.add(kVar);
                    } else {
                        m.e eVarB = kVar.b();
                        Fragment fragmentF = eVarB.f();
                        if (Boolean.TRUE.equals(map.get(eVarB))) {
                            if (FragmentManager.I0(2)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Ignoring Animator set on ");
                                sb.append(fragmentF);
                                sb.append(" as this Fragment was involved in a Transition.");
                            }
                            kVar.a();
                        } else {
                            boolean z4 = eVarB.e() == m.e.c.GONE;
                            if (z4) {
                                list2.remove(eVarB);
                            }
                            View view = fragmentF.mView;
                            viewGroupM.startViewTransition(view);
                            animator.addListener(new c(viewGroupM, view, z4, eVarB, kVar));
                            animator.setTarget(view);
                            animator.start();
                            if (FragmentManager.I0(2)) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Animator from operation ");
                                eVar = eVarB;
                                sb2.append(eVar);
                                sb2.append(" has started.");
                            } else {
                                eVar = eVarB;
                            }
                            kVar.c().setOnCancelListener(new d(animator, eVar));
                            z3 = true;
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k kVar2 = (k) it2.next();
            m.e eVarB2 = kVar2.b();
            Fragment fragmentF2 = eVarB2.f();
            if (z) {
                if (FragmentManager.I0(i2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Ignoring Animation set on ");
                    sb3.append(fragmentF2);
                    sb3.append(" as Animations cannot run alongside Transitions.");
                }
                kVar2.a();
            } else if (z3) {
                if (FragmentManager.I0(i2)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Ignoring Animation set on ");
                    sb4.append(fragmentF2);
                    sb4.append(" as Animations cannot run alongside Animators.");
                }
                kVar2.a();
            } else {
                View view2 = fragmentF2.mView;
                Animation animation = (Animation) rn1.g(((d.a) rn1.g(kVar2.e(context))).a);
                if (eVarB2.e() != m.e.c.REMOVED) {
                    view2.startAnimation(animation);
                    kVar2.a();
                    z2 = z3;
                    i3 = i2;
                } else {
                    viewGroupM.startViewTransition(view2);
                    d.b bVar = new d.b(animation, viewGroupM, view2);
                    z2 = z3;
                    bVar.setAnimationListener(new e(eVarB2, viewGroupM, view2, kVar2));
                    view2.startAnimation(bVar);
                    i3 = 2;
                    if (FragmentManager.I0(2)) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("Animation from operation ");
                        sb5.append(eVarB2);
                        sb5.append(" has started.");
                    }
                }
                kVar2.c().setOnCancelListener(new f(view2, viewGroupM, kVar2, eVarB2));
                i2 = i3;
                z3 = z2;
            }
        }
    }

    public final Map x(List list, List list2, boolean z, m.e eVar, m.e eVar2) {
        View view;
        Object obj;
        ArrayList arrayList;
        Object obj2;
        ArrayList arrayList2;
        m.e eVar3;
        m.e eVar4;
        View view2;
        Object objK;
        q8 q8Var;
        ArrayList arrayList3;
        m.e eVar5;
        ArrayList arrayList4;
        Rect rect;
        View view3;
        oh0 oh0Var;
        m.e eVar6;
        View view4;
        boolean z2 = z;
        m.e eVar7 = eVar;
        m.e eVar8 = eVar2;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        oh0 oh0Var2 = null;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (!mVar.d()) {
                oh0 oh0VarE = mVar.e();
                if (oh0Var2 == null) {
                    oh0Var2 = oh0VarE;
                } else if (oh0VarE != null && oh0Var2 != oh0VarE) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (oh0Var2 == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m mVar2 = (m) it2.next();
                map.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return map;
        }
        View view5 = new View(m().getContext());
        Rect rect2 = new Rect();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        q8 q8Var2 = new q8();
        Iterator it3 = list.iterator();
        Object obj3 = null;
        View view6 = null;
        boolean z3 = false;
        while (it3.hasNext()) {
            m mVar3 = (m) it3.next();
            if (!mVar3.i() || eVar7 == null || eVar8 == null) {
                q8Var = q8Var2;
                arrayList3 = arrayList6;
                eVar5 = eVar7;
                arrayList4 = arrayList5;
                rect = rect2;
                view3 = view5;
                oh0Var = oh0Var2;
                eVar6 = eVar8;
                view6 = view6;
            } else {
                Object objU = oh0Var2.u(oh0Var2.f(mVar3.g()));
                ArrayList<String> sharedElementSourceNames = eVar2.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementSourceNames2 = eVar.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementTargetNames = eVar.f().getSharedElementTargetNames();
                View view7 = view6;
                int i2 = 0;
                while (i2 < sharedElementTargetNames.size()) {
                    int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i2));
                    ArrayList<String> arrayList7 = sharedElementTargetNames;
                    if (iIndexOf != -1) {
                        sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i2));
                    }
                    i2++;
                    sharedElementTargetNames = arrayList7;
                }
                ArrayList<String> sharedElementTargetNames2 = eVar2.f().getSharedElementTargetNames();
                if (z2) {
                    eVar.f().getEnterTransitionCallback();
                    eVar2.f().getExitTransitionCallback();
                } else {
                    eVar.f().getExitTransitionCallback();
                    eVar2.f().getEnterTransitionCallback();
                }
                int i3 = 0;
                for (int size = sharedElementSourceNames.size(); i3 < size; size = size) {
                    q8Var2.put(sharedElementSourceNames.get(i3), sharedElementTargetNames2.get(i3));
                    i3++;
                }
                if (FragmentManager.I0(2)) {
                    Iterator<String> it4 = sharedElementTargetNames2.iterator();
                    while (it4.hasNext()) {
                        String next = it4.next();
                        Iterator<String> it5 = it4;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Name: ");
                        sb.append(next);
                        it4 = it5;
                    }
                    Iterator<String> it6 = sharedElementSourceNames.iterator();
                    while (it6.hasNext()) {
                        String next2 = it6.next();
                        Iterator<String> it7 = it6;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Name: ");
                        sb2.append(next2);
                        it6 = it7;
                    }
                }
                q8 q8Var3 = new q8();
                u(q8Var3, eVar.f().mView);
                q8Var3.o(sharedElementSourceNames);
                q8Var2.o(q8Var3.keySet());
                q8 q8Var4 = new q8();
                u(q8Var4, eVar2.f().mView);
                q8Var4.o(sharedElementTargetNames2);
                q8Var4.o(q8Var2.values());
                mh0.c(q8Var2, q8Var4);
                v(q8Var3, q8Var2.keySet());
                v(q8Var4, q8Var2.values());
                if (q8Var2.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    q8Var = q8Var2;
                    arrayList3 = arrayList6;
                    eVar5 = eVar7;
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    oh0Var = oh0Var2;
                    view6 = view7;
                    obj3 = null;
                    eVar6 = eVar8;
                } else {
                    mh0.a(eVar2.f(), eVar.f(), z2, q8Var3, true);
                    q8Var = q8Var2;
                    ArrayList arrayList8 = arrayList6;
                    zh1.a(m(), new g(eVar2, eVar, z, q8Var4));
                    arrayList5.addAll(q8Var3.values());
                    if (sharedElementSourceNames.isEmpty()) {
                        view6 = view7;
                    } else {
                        view6 = (View) q8Var3.get((String) sharedElementSourceNames.get(0));
                        oh0Var2.p(objU, view6);
                    }
                    arrayList3 = arrayList8;
                    arrayList3.addAll(q8Var4.values());
                    if (!sharedElementTargetNames2.isEmpty() && (view4 = (View) q8Var4.get((String) sharedElementTargetNames2.get(0))) != null) {
                        zh1.a(m(), new h(oh0Var2, view4, rect2));
                        z3 = true;
                    }
                    oh0Var2.s(objU, view5, arrayList5);
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    oh0Var = oh0Var2;
                    oh0Var2.n(objU, null, null, null, null, objU, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    eVar5 = eVar;
                    map.put(eVar5, bool);
                    eVar6 = eVar2;
                    map.put(eVar6, bool);
                    obj3 = objU;
                }
            }
            eVar7 = eVar5;
            arrayList5 = arrayList4;
            rect2 = rect;
            view5 = view3;
            eVar8 = eVar6;
            q8Var2 = q8Var;
            z2 = z;
            arrayList6 = arrayList3;
            oh0Var2 = oh0Var;
        }
        View view8 = view6;
        q8 q8Var5 = q8Var2;
        ArrayList arrayList9 = arrayList6;
        m.e eVar9 = eVar7;
        ArrayList arrayList10 = arrayList5;
        Rect rect3 = rect2;
        View view9 = view5;
        oh0 oh0Var3 = oh0Var2;
        boolean z4 = false;
        m.e eVar10 = eVar8;
        ArrayList arrayList11 = new ArrayList();
        Iterator it8 = list.iterator();
        Object obj4 = null;
        Object objK2 = null;
        while (it8.hasNext()) {
            m mVar4 = (m) it8.next();
            if (mVar4.d()) {
                map.put(mVar4.b(), Boolean.FALSE);
                mVar4.a();
            } else {
                Object objF = oh0Var3.f(mVar4.h());
                m.e eVarB = mVar4.b();
                boolean z5 = (obj3 == null || !(eVarB == eVar9 || eVarB == eVar10)) ? z4 : true;
                if (objF == null) {
                    if (!z5) {
                        map.put(eVarB, Boolean.FALSE);
                        mVar4.a();
                    }
                    arrayList2 = arrayList9;
                    arrayList = arrayList10;
                    view = view9;
                    objK = obj4;
                    eVar3 = eVar10;
                    view2 = view8;
                } else {
                    ArrayList arrayList12 = new ArrayList();
                    Object obj5 = obj4;
                    t(arrayList12, eVarB.f().mView);
                    if (z5) {
                        if (eVarB == eVar9) {
                            arrayList12.removeAll(arrayList10);
                        } else {
                            arrayList12.removeAll(arrayList9);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        oh0Var3.a(objF, view9);
                        arrayList2 = arrayList9;
                        arrayList = arrayList10;
                        view = view9;
                        eVar4 = eVarB;
                        obj2 = objK2;
                        eVar3 = eVar10;
                        obj = obj5;
                    } else {
                        oh0Var3.b(objF, arrayList12);
                        view = view9;
                        obj = obj5;
                        arrayList = arrayList10;
                        obj2 = objK2;
                        arrayList2 = arrayList9;
                        eVar3 = eVar10;
                        oh0Var3.n(objF, objF, arrayList12, null, null, null, null);
                        if (eVarB.e() == m.e.c.GONE) {
                            eVar4 = eVarB;
                            list2.remove(eVar4);
                            ArrayList arrayList13 = new ArrayList(arrayList12);
                            arrayList13.remove(eVar4.f().mView);
                            oh0Var3.m(objF, eVar4.f().mView, arrayList13);
                            zh1.a(m(), new i(arrayList12));
                        } else {
                            eVar4 = eVarB;
                        }
                    }
                    if (eVar4.e() == m.e.c.VISIBLE) {
                        arrayList11.addAll(arrayList12);
                        if (z3) {
                            oh0Var3.o(objF, rect3);
                        }
                        view2 = view8;
                    } else {
                        view2 = view8;
                        oh0Var3.p(objF, view2);
                    }
                    map.put(eVar4, Boolean.TRUE);
                    if (mVar4.j()) {
                        objK2 = oh0Var3.k(obj2, objF, null);
                        objK = obj;
                    } else {
                        objK = oh0Var3.k(obj, objF, null);
                        objK2 = obj2;
                    }
                }
                eVar10 = eVar3;
                obj4 = objK;
                view8 = view2;
                view9 = view;
                arrayList10 = arrayList;
                arrayList9 = arrayList2;
                z4 = false;
            }
        }
        ArrayList arrayList14 = arrayList9;
        ArrayList arrayList15 = arrayList10;
        m.e eVar11 = eVar10;
        Object objJ = oh0Var3.j(objK2, obj4, obj3);
        if (objJ == null) {
            return map;
        }
        Iterator it9 = list.iterator();
        while (it9.hasNext()) {
            m mVar5 = (m) it9.next();
            if (!mVar5.d()) {
                Object objH = mVar5.h();
                m.e eVarB2 = mVar5.b();
                boolean z6 = obj3 != null && (eVarB2 == eVar9 || eVarB2 == eVar11);
                if (objH != null || z6) {
                    if (tl2.V(m())) {
                        oh0Var3.q(mVar5.b().f(), objJ, mVar5.c(), new j(mVar5, eVarB2));
                    } else {
                        if (FragmentManager.I0(2)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("SpecialEffectsController: Container ");
                            sb3.append(m());
                            sb3.append(" has not been laid out. Completing operation ");
                            sb3.append(eVarB2);
                        }
                        mVar5.a();
                    }
                }
            }
        }
        if (!tl2.V(m())) {
            return map;
        }
        mh0.d(arrayList11, 4);
        ArrayList arrayListL = oh0Var3.l(arrayList14);
        if (FragmentManager.I0(2)) {
            Iterator it10 = arrayList15.iterator();
            while (it10.hasNext()) {
                View view10 = (View) it10.next();
                StringBuilder sb4 = new StringBuilder();
                sb4.append("View: ");
                sb4.append(view10);
                sb4.append(" Name: ");
                sb4.append(tl2.K(view10));
            }
            Iterator it11 = arrayList14.iterator();
            while (it11.hasNext()) {
                View view11 = (View) it11.next();
                StringBuilder sb5 = new StringBuilder();
                sb5.append("View: ");
                sb5.append(view11);
                sb5.append(" Name: ");
                sb5.append(tl2.K(view11));
            }
        }
        oh0Var3.c(m(), objJ);
        oh0Var3.r(m(), arrayList15, arrayList14, arrayListL, q8Var5);
        mh0.d(arrayList11, 0);
        oh0Var3.t(obj3, arrayList15, arrayList14);
        return map;
    }
}
