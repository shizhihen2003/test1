package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public class dr implements vf1 {
    public static Object a(r00 r00Var) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 4) {
            String strT = qu0Var.t();
            qu0Var.o(16);
            return strT.toCharArray();
        }
        if (qu0Var.A() == 2) {
            Number numberY = qu0Var.y();
            qu0Var.o(16);
            return numberY.toString().toCharArray();
        }
        Object objU = r00Var.u();
        if (objU instanceof String) {
            return ((String) objU).toCharArray();
        }
        if (!(objU instanceof Collection)) {
            if (objU == null) {
                return null;
            }
            return ju0.r(objU).toCharArray();
        }
        Collection collection = (Collection) objU;
        for (Object obj : collection) {
            if ((obj instanceof String) && ((String) obj).length() != 1) {
                throw new ou0("can not cast to char[]");
            }
        }
        char[] cArr = new char[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            cArr[i] = ((String) it.next()).charAt(0);
            i++;
        }
        return cArr;
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        return a(r00Var);
    }

    @Override // defpackage.vf1
    public int c() {
        return 4;
    }
}
