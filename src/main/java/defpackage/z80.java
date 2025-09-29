package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class z80 {
    public final List a = new ArrayList();

    public static final class a {
        public final Class a;
        public final y80 b;

        public a(Class cls, y80 y80Var) {
            this.a = cls;
            this.b = y80Var;
        }

        public boolean a(Class cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, y80 y80Var) {
        this.a.add(new a(cls, y80Var));
    }

    public synchronized y80 b(Class cls) {
        for (a aVar : this.a) {
            if (aVar.a(cls)) {
                return aVar.b;
            }
        }
        return null;
    }
}
