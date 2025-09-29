package defpackage;

import defpackage.ov;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class ep {
    public static final ov.a h = ov.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final ov.a i = ov.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);
    public final List a;
    public final ov b;
    public final int c;
    public final List d;
    public final boolean e;
    public final hb2 f;
    public final vk g;

    public interface b {
        void a(nj2 nj2Var, a aVar);
    }

    public ep(List list, ov ovVar, int i2, List list2, boolean z, hb2 hb2Var, vk vkVar) {
        this.a = list;
        this.b = ovVar;
        this.c = i2;
        this.d = Collections.unmodifiableList(list2);
        this.e = z;
        this.f = hb2Var;
        this.g = vkVar;
    }

    public static ep a() {
        return new a().h();
    }

    public List b() {
        return this.d;
    }

    public vk c() {
        return this.g;
    }

    public ov d() {
        return this.b;
    }

    public List e() {
        return Collections.unmodifiableList(this.a);
    }

    public hb2 f() {
        return this.f;
    }

    public int g() {
        return this.c;
    }

    public boolean h() {
        return this.e;
    }

    public static final class a {
        public final Set a;
        public mc1 b;
        public int c;
        public List d;
        public boolean e;
        public qc1 f;
        public vk g;

        public a() {
            this.a = new HashSet();
            this.b = nc1.P();
            this.c = -1;
            this.d = new ArrayList();
            this.e = false;
            this.f = qc1.f();
        }

        public static a j(nj2 nj2Var) {
            b bVarK = nj2Var.k(null);
            if (bVarK != null) {
                a aVar = new a();
                bVarK.a(nj2Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + nj2Var.u(nj2Var.toString()));
        }

        public static a k(ep epVar) {
            return new a(epVar);
        }

        public void a(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                c((ok) it.next());
            }
        }

        public void b(hb2 hb2Var) {
            this.f.e(hb2Var);
        }

        public void c(ok okVar) {
            if (this.d.contains(okVar)) {
                return;
            }
            this.d.add(okVar);
        }

        public void d(ov.a aVar, Object obj) {
            this.b.o(aVar, obj);
        }

        public void e(ov ovVar) {
            for (ov.a aVar : ovVar.d()) {
                Object objC = this.b.c(aVar, null);
                Object objF = ovVar.f(aVar);
                if (objC instanceof kc1) {
                    ((kc1) objC).a(((kc1) objF).c());
                } else {
                    if (objF instanceof kc1) {
                        objF = ((kc1) objF).clone();
                    }
                    this.b.C(aVar, ovVar.h(aVar), objF);
                }
            }
        }

        public void f(r10 r10Var) {
            this.a.add(r10Var);
        }

        public void g(String str, Object obj) {
            this.f.h(str, obj);
        }

        public ep h() {
            return new ep(new ArrayList(this.a), si1.N(this.b), this.c, this.d, this.e, hb2.b(this.f), this.g);
        }

        public void i() {
            this.a.clear();
        }

        public Set l() {
            return this.a;
        }

        public int m() {
            return this.c;
        }

        public void n(vk vkVar) {
            this.g = vkVar;
        }

        public void o(ov ovVar) {
            this.b = nc1.Q(ovVar);
        }

        public void p(int i) {
            this.c = i;
        }

        public void q(boolean z) {
            this.e = z;
        }

        public a(ep epVar) {
            HashSet hashSet = new HashSet();
            this.a = hashSet;
            this.b = nc1.P();
            this.c = -1;
            this.d = new ArrayList();
            this.e = false;
            this.f = qc1.f();
            hashSet.addAll(epVar.a);
            this.b = nc1.Q(epVar.b);
            this.c = epVar.c;
            this.d.addAll(epVar.b());
            this.e = epVar.h();
            this.f = qc1.g(epVar.f());
        }
    }
}
