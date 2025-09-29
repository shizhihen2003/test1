package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public class zc2 extends i01 {

    public class a extends m61 {
        public final /* synthetic */ z51 d;
        public final /* synthetic */ m61 e;
        public final /* synthetic */ e50 f;

        public a(z51 z51Var, m61 m61Var, e50 e50Var) {
            this.d = z51Var;
            this.e = m61Var;
            this.f = e50Var;
        }

        @Override // defpackage.m61
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public e50 a(z51 z51Var) {
            this.d.h(z51Var.f(), z51Var.a(), ((e50) z51Var.g()).a, ((e50) z51Var.b()).a, z51Var.d(), z51Var.c(), z51Var.e());
            String str = (String) this.e.a(this.d);
            e50 e50Var = (e50) (z51Var.c() == 1.0f ? z51Var.b() : z51Var.g());
            this.f.a(str, e50Var.b, e50Var.c, e50Var.d, e50Var.e, e50Var.f, e50Var.g, e50Var.h, e50Var.i, e50Var.j, e50Var.k, e50Var.l, e50Var.m);
            return this.f;
        }
    }

    public zc2(List list) {
        super(list);
    }

    @Override // defpackage.mc
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public e50 i(h01 h01Var, float f) {
        Object obj;
        m61 m61Var = this.e;
        if (m61Var == null) {
            return (f != 1.0f || (obj = h01Var.c) == null) ? (e50) h01Var.b : (e50) obj;
        }
        float f2 = h01Var.g;
        Float f3 = h01Var.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        Object obj2 = h01Var.b;
        e50 e50Var = (e50) obj2;
        Object obj3 = h01Var.c;
        return (e50) m61Var.b(f2, fFloatValue, e50Var, obj3 == null ? (e50) obj2 : (e50) obj3, f, d(), f());
    }

    public void q(m61 m61Var) {
        super.n(new a(new z51(), m61Var, new e50()));
    }
}
