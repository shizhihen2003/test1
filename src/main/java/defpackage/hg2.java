package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class hg2 {
    public static dg2 a = new ia();
    public static ThreadLocal b = new ThreadLocal();
    public static ArrayList c = new ArrayList();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public dg2 a;
        public ViewGroup b;

        /* renamed from: hg2$a$a, reason: collision with other inner class name */
        public class C0101a extends gg2 {
            public final /* synthetic */ q8 a;

            public C0101a(q8 q8Var) {
                this.a = q8Var;
            }

            @Override // dg2.g
            public void onTransitionEnd(dg2 dg2Var) {
                ((ArrayList) this.a.get(a.this.b)).remove(dg2Var);
                dg2Var.removeListener(this);
            }
        }

        public a(dg2 dg2Var, ViewGroup viewGroup) {
            this.a = dg2Var;
            this.b = viewGroup;
        }

        public final void a() {
            this.b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!hg2.c.remove(this.b)) {
                return true;
            }
            q8 q8VarB = hg2.b();
            ArrayList arrayList = (ArrayList) q8VarB.get(this.b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                q8VarB.put(this.b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.a);
            this.a.addListener(new C0101a(q8VarB));
            this.a.captureValues(this.b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((dg2) it.next()).resume(this.b);
                }
            }
            this.a.playTransition(this.b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            hg2.c.remove(this.b);
            ArrayList arrayList = (ArrayList) hg2.b().get(this.b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((dg2) it.next()).resume(this.b);
                }
            }
            this.a.clearValues(true);
        }
    }

    public static void a(ViewGroup viewGroup, dg2 dg2Var) {
        if (c.contains(viewGroup) || !tl2.V(viewGroup)) {
            return;
        }
        c.add(viewGroup);
        if (dg2Var == null) {
            dg2Var = a;
        }
        dg2 dg2VarMo39clone = dg2Var.mo39clone();
        d(viewGroup, dg2VarMo39clone);
        d02.b(viewGroup, null);
        c(viewGroup, dg2VarMo39clone);
    }

    public static q8 b() {
        q8 q8Var;
        WeakReference weakReference = (WeakReference) b.get();
        if (weakReference != null && (q8Var = (q8) weakReference.get()) != null) {
            return q8Var;
        }
        q8 q8Var2 = new q8();
        b.set(new WeakReference(q8Var2));
        return q8Var2;
    }

    public static void c(ViewGroup viewGroup, dg2 dg2Var) {
        if (dg2Var == null || viewGroup == null) {
            return;
        }
        a aVar = new a(dg2Var, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    public static void d(ViewGroup viewGroup, dg2 dg2Var) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((dg2) it.next()).pause(viewGroup);
            }
        }
        if (dg2Var != null) {
            dg2Var.captureValues(viewGroup, true);
        }
        d02.a(viewGroup);
    }
}
