package defpackage;

import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class w41 {
    public Map c;
    public Map d;
    public Map e;
    public List f;
    public w52 g;
    public q41 h;
    public List i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public final kk1 a = new kk1();
    public final HashSet b = new HashSet();
    public int o = 0;

    public void a(String str) {
        z31.c(str);
        this.b.add(str);
    }

    public Rect b() {
        return this.j;
    }

    public w52 c() {
        return this.g;
    }

    public float d() {
        return (long) ((e() / this.m) * 1000.0f);
    }

    public float e() {
        return this.l - this.k;
    }

    public float f() {
        return this.l;
    }

    public Map g() {
        return this.e;
    }

    public float h(float f) {
        return nb1.i(this.k, this.l, f);
    }

    public float i() {
        return this.m;
    }

    public Map j() {
        return this.d;
    }

    public List k() {
        return this.i;
    }

    public s81 l(String str) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            s81 s81Var = (s81) this.f.get(i);
            if (s81Var.a(str)) {
                return s81Var;
            }
        }
        return null;
    }

    public int m() {
        return this.o;
    }

    public kk1 n() {
        return this.a;
    }

    public List o(String str) {
        return (List) this.c.get(str);
    }

    public float p() {
        return this.k;
    }

    public boolean q() {
        return this.n;
    }

    public void r(int i) {
        this.o += i;
    }

    public void s(Rect rect, float f, float f2, float f3, List list, q41 q41Var, Map map, Map map2, w52 w52Var, Map map3, List list2) {
        this.j = rect;
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.i = list;
        this.h = q41Var;
        this.c = map;
        this.d = map2;
        this.g = w52Var;
        this.e = map3;
        this.f = list2;
    }

    public v01 t(long j) {
        return (v01) this.h.e(j);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            sb.append(((v01) it.next()).y("\t"));
        }
        return sb.toString();
    }

    public void u(boolean z) {
        this.n = z;
    }

    public void v(boolean z) {
        this.a.b(z);
    }
}
