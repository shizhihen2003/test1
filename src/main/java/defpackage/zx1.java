package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class zx1 {
    public final List a = new ArrayList();

    public static final class a {
        public final Class a;
        public final yx1 b;

        public a(Class cls, yx1 yx1Var) {
            this.a = cls;
            this.b = yx1Var;
        }

        public boolean a(Class cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, yx1 yx1Var) {
        this.a.add(new a(cls, yx1Var));
    }

    public synchronized yx1 b(Class cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) this.a.get(i);
            if (aVar.a(cls)) {
                return aVar.b;
            }
        }
        return null;
    }
}
