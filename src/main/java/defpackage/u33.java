package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class u33 {
    public static u33 b = new u33();
    public ArrayList a = new ArrayList();

    public interface a {
        void D();
    }

    public static u33 a() {
        return b;
    }

    public final void b(a aVar) {
        this.a.add(aVar);
    }

    public final void c() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.D();
            }
        }
    }

    public final void d(a aVar) {
        this.a.remove(aVar);
    }
}
