package defpackage;

import defpackage.gw1;
import defpackage.rb1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class hc1 {
    public static final c e = new c();
    public static final rb1 f = new a();
    public final List a;
    public final c b;
    public final Set c;
    public final ym1 d;

    public static class a implements rb1 {
        @Override // defpackage.rb1
        public boolean a(Object obj) {
            return false;
        }

        @Override // defpackage.rb1
        public rb1.a b(Object obj, int i, int i2, ji1 ji1Var) {
            return null;
        }
    }

    public static class b {
        public final Class a;
        public final Class b;
        public final sb1 c;

        public b(Class cls, Class cls2, sb1 sb1Var) {
            this.a = cls;
            this.b = cls2;
            this.c = sb1Var;
        }

        public boolean a(Class cls) {
            return this.a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            return a(cls) && this.b.isAssignableFrom(cls2);
        }
    }

    public static class c {
        public gc1 a(List list, ym1 ym1Var) {
            return new gc1(list, ym1Var);
        }
    }

    public hc1(ym1 ym1Var) {
        this(ym1Var, e);
    }

    public static rb1 f() {
        return f;
    }

    public final void a(Class cls, Class cls2, sb1 sb1Var, boolean z) {
        b bVar = new b(cls, cls2, sb1Var);
        List list = this.a;
        list.add(z ? list.size() : 0, bVar);
    }

    public synchronized void b(Class cls, Class cls2, sb1 sb1Var) {
        a(cls, cls2, sb1Var, true);
    }

    public final rb1 c(b bVar) {
        return (rb1) qn1.d(bVar.c.b(this));
    }

    public synchronized rb1 d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.b(cls, cls2)) {
                    this.c.add(bVar);
                    arrayList.add(c(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.b.a(arrayList, this.d);
            }
            if (arrayList.size() == 1) {
                return (rb1) arrayList.get(0);
            }
            if (!z) {
                throw new gw1.c(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.a) {
                if (!this.c.contains(bVar) && bVar.a(cls)) {
                    this.c.add(bVar);
                    arrayList.add(c(bVar));
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.a(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }

    public hc1(ym1 ym1Var, c cVar) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = ym1Var;
        this.b = cVar;
    }
}
