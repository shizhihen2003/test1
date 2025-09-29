package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w33 {
    public static w33 b = new w33();
    public ArrayList a = new ArrayList();

    public interface a {
        void z();
    }

    public static w33 a() {
        return b;
    }

    public final synchronized void b(a aVar) {
        this.a.add(aVar);
    }

    public final synchronized void c() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.z();
            }
        }
    }

    public final synchronized void d(a aVar) {
        this.a.remove(aVar);
    }
}
