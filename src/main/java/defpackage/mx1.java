package defpackage;

import android.util.Size;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class mx1 {
    public final eb0 a;

    public mx1() {
        this((eb0) q30.a(eb0.class));
    }

    public List a(z82.b bVar, List list) {
        Size sizeA;
        eb0 eb0Var = this.a;
        if (eb0Var == null || (sizeA = eb0Var.a(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeA);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (!size.equals(sizeA)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public mx1(eb0 eb0Var) {
        this.a = eb0Var;
    }
}
