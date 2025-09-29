package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import defpackage.dg2;
import defpackage.ro;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ph0 extends oh0 {

    public class a extends dg2.f {
        public final /* synthetic */ Rect a;

        public a(Rect rect) {
            this.a = rect;
        }

        @Override // dg2.f
        public Rect a(dg2 dg2Var) {
            return this.a;
        }
    }

    public class b implements dg2.g {
        public final /* synthetic */ View a;
        public final /* synthetic */ ArrayList b;

        public b(View view, ArrayList arrayList) {
            this.a = view;
            this.b = arrayList;
        }

        @Override // dg2.g
        public void onTransitionCancel(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            dg2Var.removeListener(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }

        @Override // dg2.g
        public void onTransitionPause(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionResume(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionStart(dg2 dg2Var) {
            dg2Var.removeListener(this);
            dg2Var.addListener(this);
        }
    }

    public class c extends gg2 {
        public final /* synthetic */ Object a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ ArrayList d;
        public final /* synthetic */ Object e;
        public final /* synthetic */ ArrayList f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            dg2Var.removeListener(this);
        }

        @Override // defpackage.gg2, dg2.g
        public void onTransitionStart(dg2 dg2Var) {
            Object obj = this.a;
            if (obj != null) {
                ph0.this.w(obj, this.b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                ph0.this.w(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                ph0.this.w(obj3, this.f, null);
            }
        }
    }

    public class d implements ro.b {
        public final /* synthetic */ dg2 a;

        public d(dg2 dg2Var) {
            this.a = dg2Var;
        }

        @Override // ro.b
        public void a() {
            this.a.cancel();
        }
    }

    public class e implements dg2.g {
        public final /* synthetic */ Runnable a;

        public e(Runnable runnable) {
            this.a = runnable;
        }

        @Override // dg2.g
        public void onTransitionCancel(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionEnd(dg2 dg2Var) {
            this.a.run();
        }

        @Override // dg2.g
        public void onTransitionPause(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionResume(dg2 dg2Var) {
        }

        @Override // dg2.g
        public void onTransitionStart(dg2 dg2Var) {
        }
    }

    public class f extends dg2.f {
        public final /* synthetic */ Rect a;

        public f(Rect rect) {
            this.a = rect;
        }

        @Override // dg2.f
        public Rect a(dg2 dg2Var) {
            Rect rect = this.a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.a;
        }
    }

    public static boolean v(dg2 dg2Var) {
        return (oh0.i(dg2Var.getTargetIds()) && oh0.i(dg2Var.getTargetNames()) && oh0.i(dg2Var.getTargetTypes())) ? false : true;
    }

    @Override // defpackage.oh0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((dg2) obj).addTarget(view);
        }
    }

    @Override // defpackage.oh0
    public void b(Object obj, ArrayList arrayList) {
        dg2 dg2Var = (dg2) obj;
        if (dg2Var == null) {
            return;
        }
        int i = 0;
        if (dg2Var instanceof kg2) {
            kg2 kg2Var = (kg2) dg2Var;
            int iZ = kg2Var.z();
            while (i < iZ) {
                b(kg2Var.y(i), arrayList);
                i++;
            }
            return;
        }
        if (v(dg2Var) || !oh0.i(dg2Var.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            dg2Var.addTarget((View) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.oh0
    public void c(ViewGroup viewGroup, Object obj) {
        hg2.a(viewGroup, (dg2) obj);
    }

    @Override // defpackage.oh0
    public boolean e(Object obj) {
        return obj instanceof dg2;
    }

    @Override // defpackage.oh0
    public Object f(Object obj) {
        if (obj != null) {
            return ((dg2) obj).mo39clone();
        }
        return null;
    }

    @Override // defpackage.oh0
    public Object j(Object obj, Object obj2, Object obj3) {
        dg2 dg2VarI = (dg2) obj;
        dg2 dg2Var = (dg2) obj2;
        dg2 dg2Var2 = (dg2) obj3;
        if (dg2VarI != null && dg2Var != null) {
            dg2VarI = new kg2().w(dg2VarI).w(dg2Var).I(1);
        } else if (dg2VarI == null) {
            dg2VarI = dg2Var != null ? dg2Var : null;
        }
        if (dg2Var2 == null) {
            return dg2VarI;
        }
        kg2 kg2Var = new kg2();
        if (dg2VarI != null) {
            kg2Var.w(dg2VarI);
        }
        kg2Var.w(dg2Var2);
        return kg2Var;
    }

    @Override // defpackage.oh0
    public Object k(Object obj, Object obj2, Object obj3) {
        kg2 kg2Var = new kg2();
        if (obj != null) {
            kg2Var.w((dg2) obj);
        }
        if (obj2 != null) {
            kg2Var.w((dg2) obj2);
        }
        if (obj3 != null) {
            kg2Var.w((dg2) obj3);
        }
        return kg2Var;
    }

    @Override // defpackage.oh0
    public void m(Object obj, View view, ArrayList arrayList) {
        ((dg2) obj).addListener(new b(view, arrayList));
    }

    @Override // defpackage.oh0
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((dg2) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // defpackage.oh0
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((dg2) obj).setEpicenterCallback(new f(rect));
        }
    }

    @Override // defpackage.oh0
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((dg2) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // defpackage.oh0
    public void q(Fragment fragment, Object obj, ro roVar, Runnable runnable) {
        dg2 dg2Var = (dg2) obj;
        roVar.setOnCancelListener(new d(dg2Var));
        dg2Var.addListener(new e(runnable));
    }

    @Override // defpackage.oh0
    public void s(Object obj, View view, ArrayList arrayList) {
        kg2 kg2Var = (kg2) obj;
        List<View> targets = kg2Var.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            oh0.d(targets, (View) arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        b(kg2Var, arrayList);
    }

    @Override // defpackage.oh0
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        kg2 kg2Var = (kg2) obj;
        if (kg2Var != null) {
            kg2Var.getTargets().clear();
            kg2Var.getTargets().addAll(arrayList2);
            w(kg2Var, arrayList, arrayList2);
        }
    }

    @Override // defpackage.oh0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        kg2 kg2Var = new kg2();
        kg2Var.w((dg2) obj);
        return kg2Var;
    }

    public void w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        dg2 dg2Var = (dg2) obj;
        int i = 0;
        if (dg2Var instanceof kg2) {
            kg2 kg2Var = (kg2) dg2Var;
            int iZ = kg2Var.z();
            while (i < iZ) {
                w(kg2Var.y(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (v(dg2Var)) {
            return;
        }
        List<View> targets = dg2Var.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                dg2Var.addTarget((View) arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                dg2Var.removeTarget((View) arrayList.get(size2));
            }
        }
    }
}
