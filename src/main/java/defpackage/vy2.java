package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class vy2 {
    public b03 b;
    public List a = new ArrayList();
    public ArrayList c = new ArrayList();

    public class a implements Comparator {
        public a() {
        }

        public static int a(c03 c03Var, c03 c03Var2) {
            return c03Var2.c - c03Var.c;
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return a((c03) obj, (c03) obj2);
        }
    }

    public static List a(List list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            c03 c03Var = (c03) list.get(i);
            map.put(Integer.valueOf(c03Var.c), c03Var);
        }
        arrayList.addAll(map.values());
        return arrayList;
    }

    public static boolean c(List list, List list2) {
        if (list != null && list2 != null) {
            int size = list.size();
            int size2 = list2.size();
            int i = size + size2;
            if (size <= size2) {
                list2 = list;
                list = list2;
            }
            HashMap map = new HashMap(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                map.put(Long.valueOf(((c03) it.next()).a), 1);
            }
            Iterator it2 = list2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (((Integer) map.get(Long.valueOf(((c03) it2.next()).a))) != null) {
                    i2++;
                }
            }
            if (i2 * 2.0d >= i * 0.5d) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(b03 b03Var, long j, long j2) {
        return j > 0 && j2 - j < ((long) ((b03Var.g > 10.0f ? 1 : (b03Var.g == 10.0f ? 0 : -1)) >= 0 ? 2000 : 3500));
    }

    public final List b(b03 b03Var, List list, boolean z, long j, long j2) {
        if (!h(b03Var, list, z, j, j2)) {
            return null;
        }
        g(this.c, list);
        this.a.clear();
        this.a.addAll(list);
        this.b = b03Var;
        return this.c;
    }

    public final boolean d(b03 b03Var) {
        float f = b03Var.g;
        float f2 = 10.0f;
        if (f > 10.0f) {
            f2 = 200.0f;
        } else if (f > 2.0f) {
            f2 = 50.0f;
        }
        return b03Var.a(this.b) > ((double) f2);
    }

    public final List f(List list) {
        Collections.sort(list, new a());
        return list;
    }

    public final void g(List list, List list2) {
        list.clear();
        if (list2 != null) {
            List listF = f(a(list2));
            int size = listF.size();
            if (size > 40) {
                size = 40;
            }
            for (int i = 0; i < size; i++) {
                list.add(listF.get(i));
            }
        }
    }

    public final boolean h(b03 b03Var, List list, boolean z, long j, long j2) {
        if (!z || !e(b03Var, j, j2) || list == null || list.size() <= 0) {
            return false;
        }
        if (this.b == null) {
            return true;
        }
        boolean zD = d(b03Var);
        return !zD ? true ^ c(list, this.a) : zD;
    }
}
