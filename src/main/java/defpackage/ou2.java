package defpackage;

import defpackage.mu2;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class ou2 extends nu2 {
    public double j;

    public static class a {
        public abstract boolean a(Object obj);
    }

    public ou2(String... strArr) {
        super(strArr);
        this.j = 0.0d;
    }

    @Override // defpackage.nu2
    public final void c(mu2.a aVar) {
        super.c(aVar);
        if (aVar != null) {
            this.j = aVar.h();
        }
    }

    @Override // defpackage.nu2
    public final boolean f(LinkedHashMap linkedHashMap, mu2.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.f(linkedHashMap, bVar);
            }
            for (mu2.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.a) != null && str.equals(bVar.a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.nu2
    public final Object g(LinkedHashMap linkedHashMap, mu2.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.g(linkedHashMap, bVar);
            }
            for (mu2.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.a) != null && str.equals(bVar.a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return linkedHashMap.get(bVar2);
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.nu2
    public final Object k(LinkedHashMap linkedHashMap, mu2.b bVar) {
        mu2.b bVar2;
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.k(linkedHashMap, bVar);
            }
            Iterator it = linkedHashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    bVar2 = null;
                    break;
                }
                bVar2 = (mu2.b) it.next();
                if (bVar2 != null && (str = bVar2.a) != null && str.equals(bVar.a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        break;
                    }
                }
            }
            if (bVar2 != null) {
                return linkedHashMap.remove(bVar2);
            }
        }
        return null;
    }

    public final double l() {
        return this.j;
    }
}
