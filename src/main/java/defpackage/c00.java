package defpackage;

import com.bumptech.glide.c;
import com.bumptech.glide.load.data.a;
import defpackage.d00;
import defpackage.rb1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class c00 {
    public final List a = new ArrayList();
    public final List b = new ArrayList();
    public c c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public d00.e h;
    public ji1 i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public oz0 n;
    public po1 o;
    public e40 p;
    public boolean q;
    public boolean r;

    public void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    public r8 b() {
        return this.c.b();
    }

    public List c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                rb1.a aVar = (rb1.a) listG.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public c40 d() {
        return this.h.a();
    }

    public e40 e() {
        return this.p;
    }

    public int f() {
        return this.f;
    }

    public List g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listI = this.c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                rb1.a aVarB = ((rb1) listI.get(i)).b(this.d, this.e, this.f, this.i);
                if (aVarB != null) {
                    this.a.add(aVarB);
                }
            }
        }
        return this.a;
    }

    public v21 h(Class cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    public Class i() {
        return this.d.getClass();
    }

    public List j(File file) {
        return this.c.i().i(file);
    }

    public ji1 k() {
        return this.i;
    }

    public po1 l() {
        return this.o;
    }

    public List m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    public yx1 n(px1 px1Var) {
        return this.c.i().k(px1Var);
    }

    public a o(Object obj) {
        return this.c.i().l(obj);
    }

    public oz0 p() {
        return this.n;
    }

    public y80 q(Object obj) {
        return this.c.i().m(obj);
    }

    public Class r() {
        return this.k;
    }

    public ag2 s(Class cls) {
        ag2 ag2Var = (ag2) this.j.get(cls);
        if (ag2Var == null) {
            Iterator it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    ag2Var = (ag2) entry.getValue();
                    break;
                }
            }
        }
        if (ag2Var != null) {
            return ag2Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return ui2.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public int t() {
        return this.e;
    }

    public boolean u(Class cls) {
        return h(cls) != null;
    }

    public void v(c cVar, Object obj, oz0 oz0Var, int i, int i2, e40 e40Var, Class cls, Class cls2, po1 po1Var, ji1 ji1Var, Map map, boolean z, boolean z2, d00.e eVar) {
        this.c = cVar;
        this.d = obj;
        this.n = oz0Var;
        this.e = i;
        this.f = i2;
        this.p = e40Var;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.o = po1Var;
        this.i = ji1Var;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    public boolean w(px1 px1Var) {
        return this.c.i().n(px1Var);
    }

    public boolean x() {
        return this.r;
    }

    public boolean y(oz0 oz0Var) {
        List listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (((rb1.a) listG.get(i)).a.equals(oz0Var)) {
                return true;
            }
        }
        return false;
    }
}
