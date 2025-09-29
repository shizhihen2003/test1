package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public interface rb1 {

    public static class a {
        public final oz0 a;
        public final List b;
        public final jz c;

        public a(oz0 oz0Var, jz jzVar) {
            this(oz0Var, Collections.emptyList(), jzVar);
        }

        public a(oz0 oz0Var, List list, jz jzVar) {
            this.a = (oz0) qn1.d(oz0Var);
            this.b = (List) qn1.d(list);
            this.c = (jz) qn1.d(jzVar);
        }
    }

    boolean a(Object obj);

    a b(Object obj, int i, int i2, ji1 ji1Var);
}
