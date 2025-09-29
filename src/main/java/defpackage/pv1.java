package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class pv1 {
    public static yc0 a(Map map, String str) {
        yc0 yc0VarA = yy.i().a(str);
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yc0VarA.e(str2, (String) it.next());
                }
            }
        }
        return yc0VarA;
    }

    public static boolean b(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    public static yc0 c(Map map, yc0 yc0Var, List list) {
        int iD = yc0Var.d();
        String strF = yc0Var.f("Location");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (b(iD)) {
            if (strF == null) {
                throw new IllegalAccessException(td0.n("receive %d (redirect) but the location is null with response [%s]", Integer.valueOf(iD), yc0Var.b()));
            }
            if (fd0.a) {
                fd0.a(pv1.class, "redirect to %s with %d, %s", strF, Integer.valueOf(iD), arrayList);
            }
            yc0Var.g();
            yc0Var = a(map, strF);
            arrayList.add(strF);
            yc0Var.execute();
            iD = yc0Var.d();
            strF = yc0Var.f("Location");
            i++;
            if (i >= 10) {
                throw new IllegalAccessException(td0.n("redirect too many times! %s", arrayList));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return yc0Var;
    }
}
