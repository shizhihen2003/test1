package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class vj1 {
    public final List a;
    public final List b;
    public final ks0 c;
    public final List d;

    public static class b {
        public final List a = new ArrayList();
        public final List b = new ArrayList();
        public final List c = new ArrayList();
        public Set d = h50.r();
        public ks0 e;

        public class a implements ks0 {
            public a() {
            }

            @Override // defpackage.ks0
            public hs0 a(is0 is0Var) {
                return new ls0(is0Var);
            }
        }

        public vj1 f() {
            return new vj1(this);
        }

        public final ks0 g() {
            ks0 ks0Var = this.e;
            return ks0Var != null ? ks0Var : new a();
        }
    }

    public final h50 a() {
        return new h50(this.a, this.c, this.b);
    }

    public oe1 b(String str) {
        if (str != null) {
            return c(a().t(str));
        }
        throw new NullPointerException("input must not be null");
    }

    public final oe1 c(oe1 oe1Var) {
        Iterator it = this.d.iterator();
        if (!it.hasNext()) {
            return oe1Var;
        }
        df2.a(it.next());
        throw null;
    }

    public vj1(b bVar) {
        this.a = h50.k(bVar.a, bVar.d);
        ks0 ks0VarG = bVar.g();
        this.c = ks0VarG;
        this.d = bVar.c;
        List list = bVar.b;
        this.b = list;
        ks0VarG.a(new js0(list, Collections.emptyMap()));
    }
}
