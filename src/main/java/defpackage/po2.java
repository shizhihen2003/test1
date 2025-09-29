package defpackage;

import com.hyphenate.util.HanziToPinyin;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class po2 {
    public static int g;
    public int b;
    public int d;
    public ArrayList a = new ArrayList();
    public boolean c = false;
    public ArrayList e = null;
    public int f = -1;

    public class a {
        public WeakReference a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a(aw awVar, z11 z11Var, int i) {
            this.a = new WeakReference(awVar);
            this.b = z11Var.y(awVar.Q);
            this.c = z11Var.y(awVar.R);
            this.d = z11Var.y(awVar.S);
            this.e = z11Var.y(awVar.T);
            this.f = z11Var.y(awVar.U);
            this.g = i;
        }
    }

    public po2(int i) {
        int i2 = g;
        g = i2 + 1;
        this.b = i2;
        this.d = i;
    }

    public boolean a(aw awVar) {
        if (this.a.contains(awVar)) {
            return false;
        }
        this.a.add(awVar);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.a.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                po2 po2Var = (po2) arrayList.get(i);
                if (this.f == po2Var.b) {
                    g(this.d, po2Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public final String e() {
        int i = this.d;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    public int f(z11 z11Var, int i) {
        if (this.a.size() == 0) {
            return 0;
        }
        return j(z11Var, this.a, i);
    }

    public void g(int i, po2 po2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            aw awVar = (aw) it.next();
            po2Var.a(awVar);
            if (i == 0) {
                awVar.S0 = po2Var.c();
            } else {
                awVar.T0 = po2Var.c();
            }
        }
        this.f = po2Var.b;
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(int i) {
        this.d = i;
    }

    public final int j(z11 z11Var, ArrayList arrayList, int i) {
        int iY;
        int iY2;
        bw bwVar = (bw) ((aw) arrayList.get(0)).M();
        z11Var.E();
        bwVar.g(z11Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((aw) arrayList.get(i2)).g(z11Var, false);
        }
        if (i == 0 && bwVar.g1 > 0) {
            qq.b(bwVar, z11Var, arrayList, 0);
        }
        if (i == 1 && bwVar.h1 > 0) {
            qq.b(bwVar, z11Var, arrayList, 1);
        }
        try {
            z11Var.A();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.e = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new a((aw) arrayList.get(i3), z11Var, i));
        }
        if (i == 0) {
            iY = z11Var.y(bwVar.Q);
            iY2 = z11Var.y(bwVar.S);
            z11Var.E();
        } else {
            iY = z11Var.y(bwVar.R);
            iY2 = z11Var.y(bwVar.T);
            z11Var.E();
        }
        return iY2 - iY;
    }

    public String toString() {
        String str = e() + " [" + this.b + "] <";
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            str = str + HanziToPinyin.Token.SEPARATOR + ((aw) it.next()).v();
        }
        return str + " >";
    }
}
