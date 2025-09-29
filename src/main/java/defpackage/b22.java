package defpackage;

import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class b22 {
    public List a = null;
    public List b = null;
    public List c = null;
    public List d = null;
    public List e = null;
    public List f = null;
    public List g = null;
    public List h = null;
    public boolean i = true;

    public void b(a22 a22Var) {
    }

    public boolean c(ev0 ev0Var, Object obj, String str, Object obj2) {
        List list = ev0Var.c;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.c;
        if (list2 == null) {
            return true;
        }
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        df2.a(it2.next());
        throw null;
    }

    public boolean e(ev0 ev0Var, Object obj, String str) {
        List list = ev0Var.f;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.f;
        if (list2 == null) {
            return true;
        }
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        df2.a(it2.next());
        throw null;
    }

    public String f(ev0 ev0Var, Object obj, String str, Object obj2) {
        List list = ev0Var.e;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.e;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                df2.a(it2.next());
                throw null;
            }
        }
        return str;
    }

    public Object g(ev0 ev0Var, gd gdVar, Object obj, String str, Object obj2, int i) {
        boolean z;
        if (obj2 != null) {
            int i2 = ev0Var.k.c;
            d22 d22Var = d22.WriteNonStringValueAsString;
            if ((d22.b(i2, i, d22Var) || !(gdVar == null || (gdVar.a() & d22Var.a) == 0)) && (((z = obj2 instanceof Number)) || (obj2 instanceof Boolean))) {
                String strB = (!z || gdVar == null) ? null : gdVar.b();
                obj2 = strB != null ? new DecimalFormat(strB).format(obj2) : obj2.toString();
            } else if (gdVar != null && gdVar.c()) {
                obj2 = ju0.i((String) obj2);
            }
        }
        List list = ev0Var.d;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
        List list2 = this.d;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                df2.a(it2.next());
                throw null;
            }
        }
        List list3 = ev0Var.h;
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            if (it3.hasNext()) {
                df2.a(it3.next());
                throw null;
            }
        }
        List list4 = this.h;
        if (list4 != null) {
            Iterator it4 = list4.iterator();
            if (it4.hasNext()) {
                df2.a(it4.next());
                throw null;
            }
        }
        return obj2;
    }
}
