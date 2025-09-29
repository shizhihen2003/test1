package defpackage;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class kk1 {
    public boolean a = false;
    public final Set b = new x8();
    public final Map c = new HashMap();
    public final Comparator d = new a();

    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(nj1 nj1Var, nj1 nj1Var2) {
            float fFloatValue = ((Float) nj1Var.b).floatValue();
            float fFloatValue2 = ((Float) nj1Var2.b).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public void a(String str, float f) {
        if (this.a) {
            r91 r91Var = (r91) this.c.get(str);
            if (r91Var == null) {
                r91Var = new r91();
                this.c.put(str, r91Var);
            }
            r91Var.a(f);
            if (str.equals("__container")) {
                Iterator it = this.b.iterator();
                if (it.hasNext()) {
                    df2.a(it.next());
                    throw null;
                }
            }
        }
    }

    public void b(boolean z) {
        this.a = z;
    }
}
