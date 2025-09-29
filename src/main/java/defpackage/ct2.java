package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ct2 {
    public static ct2 b = new ct2();
    public ArrayList a = new ArrayList();

    public interface a {
    }

    public static ct2 a() {
        return b;
    }

    public final synchronized void b(a aVar) {
        this.a.remove(aVar);
    }

    public final synchronized void c() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
