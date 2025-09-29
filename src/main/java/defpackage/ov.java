package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public interface ov {

    public static abstract class a {
        public static a a(String str, Class cls) {
            return b(str, cls, null);
        }

        public static a b(String str, Class cls, Object obj) {
            return new za(str, cls, obj);
        }

        public abstract String c();

        public abstract Object d();

        public abstract Class e();
    }

    public interface b {
        boolean a(a aVar);
    }

    public enum c {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    static ov w(ov ovVar, ov ovVar2) {
        if (ovVar == null && ovVar2 == null) {
            return si1.M();
        }
        nc1 nc1VarQ = ovVar2 != null ? nc1.Q(ovVar2) : nc1.P();
        if (ovVar != null) {
            for (a aVar : ovVar.d()) {
                nc1VarQ.C(aVar, ovVar.h(aVar), ovVar.f(aVar));
            }
        }
        return si1.N(nc1VarQ);
    }

    static boolean x(c cVar, c cVar2) {
        c cVar3 = c.ALWAYS_OVERRIDE;
        if (cVar == cVar3 && cVar2 == cVar3) {
            return true;
        }
        c cVar4 = c.REQUIRED;
        return cVar == cVar4 && cVar2 == cVar4;
    }

    Object a(a aVar, c cVar);

    Set b(a aVar);

    Object c(a aVar, Object obj);

    Set d();

    void e(String str, b bVar);

    Object f(a aVar);

    boolean g(a aVar);

    c h(a aVar);
}
