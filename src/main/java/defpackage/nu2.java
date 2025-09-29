package defpackage;

import defpackage.mu2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class nu2 {
    public boolean a = true;
    public long b = 86400;
    public int c = 10;
    public long d = 0;
    public final LinkedHashMap e = new LinkedHashMap();
    public final Object f = new Object();
    public final LinkedHashMap g = new LinkedHashMap();
    public final Object h = new Object();
    public ArrayList i = new ArrayList();

    public nu2(String... strArr) {
        e(strArr);
    }

    public final mu2.c a(mu2.b bVar) {
        if (!this.a || bVar == null || !j(bVar)) {
            return null;
        }
        h();
        synchronized (this.f) {
            try {
                if (f(this.e, bVar)) {
                    return new mu2.c(g(this.e, bVar), true);
                }
                synchronized (this.h) {
                    if (f(this.g, bVar)) {
                        while (!f(this.e, bVar) && f(this.g, bVar)) {
                            try {
                                this.h.wait(1000L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        this.g.put(bVar, null);
                    }
                }
                return new mu2.c(g(this.e, bVar), false);
            } finally {
            }
        }
    }

    public final void b() {
        mu2.b bVar;
        int size = this.e.size();
        if (size <= 0 || size < this.c) {
            return;
        }
        Iterator it = this.e.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            } else {
                bVar = (mu2.b) it.next();
                if (bVar != null) {
                    break;
                }
            }
        }
        k(this.e, bVar);
    }

    public void c(mu2.a aVar) {
        if (aVar != null) {
            this.a = aVar.e();
            this.b = aVar.f();
            this.c = aVar.g();
        }
    }

    public final void d(mu2.b bVar, Object obj) {
        if (this.a && bVar != null && j(bVar)) {
            i(bVar, obj);
            synchronized (this.h) {
                k(this.g, bVar);
                this.h.notify();
            }
        }
    }

    public final void e(String... strArr) {
        this.d = System.currentTimeMillis();
        this.e.clear();
        this.i.clear();
        for (String str : strArr) {
            if (str != null) {
                this.i.add(str);
            }
        }
    }

    public boolean f(LinkedHashMap linkedHashMap, mu2.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return false;
        }
        return linkedHashMap.containsKey(bVar);
    }

    public Object g(LinkedHashMap linkedHashMap, mu2.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.get(bVar);
    }

    public final void h() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.d) / 1000 > this.b) {
            this.e.clear();
            this.d = jCurrentTimeMillis;
        }
    }

    public final void i(mu2.b bVar, Object obj) {
        synchronized (this.f) {
            b();
            h();
            this.e.put(bVar, obj);
        }
    }

    public final boolean j(mu2.b bVar) {
        if (bVar != null && bVar.a != null) {
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && bVar.a.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Object k(LinkedHashMap linkedHashMap, mu2.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.remove(bVar);
    }
}
