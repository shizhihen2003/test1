package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class l20 implements j20 {
    public qo2 d;
    public int f;
    public int g;
    public j20 a = null;
    public boolean b = false;
    public boolean c = false;
    public a e = a.UNKNOWN;
    public int h = 1;
    public w30 i = null;
    public boolean j = false;
    public List k = new ArrayList();
    public List l = new ArrayList();

    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public l20(qo2 qo2Var) {
        this.d = qo2Var;
    }

    @Override // defpackage.j20
    public void a(j20 j20Var) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            if (!((l20) it.next()).j) {
                return;
            }
        }
        this.c = true;
        j20 j20Var2 = this.a;
        if (j20Var2 != null) {
            j20Var2.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        l20 l20Var = null;
        int i = 0;
        for (l20 l20Var2 : this.l) {
            if (!(l20Var2 instanceof w30)) {
                i++;
                l20Var = l20Var2;
            }
        }
        if (l20Var != null && i == 1 && l20Var.j) {
            w30 w30Var = this.i;
            if (w30Var != null) {
                if (!w30Var.j) {
                    return;
                } else {
                    this.f = this.h * w30Var.g;
                }
            }
            d(l20Var.g + this.f);
        }
        j20 j20Var3 = this.a;
        if (j20Var3 != null) {
            j20Var3.a(this);
        }
    }

    public void b(j20 j20Var) {
        this.k.add(j20Var);
        if (this.j) {
            j20Var.a(j20Var);
        }
    }

    public void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (j20 j20Var : this.k) {
            j20Var.a(j20Var);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.v());
        sb.append(":");
        sb.append(this.e);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
