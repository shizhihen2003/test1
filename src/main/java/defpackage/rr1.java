package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class rr1 {
    public final List a;

    public rr1(List list) {
        this.a = new ArrayList(list);
    }

    public boolean a(Class cls) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((qr1) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public qr1 b(Class cls) {
        for (qr1 qr1Var : this.a) {
            if (qr1Var.getClass() == cls) {
                return qr1Var;
            }
        }
        return null;
    }
}
