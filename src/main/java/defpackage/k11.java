package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class k11 implements tm {
    public int b;

    public k11(int i) {
        this.b = i;
    }

    @Override // defpackage.tm
    public List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            um umVar = (um) it.next();
            rn1.b(umVar instanceof vm, "The camera info doesn't contain internal implementation.");
            Integer numC = ((vm) umVar).c();
            if (numC != null && numC.intValue() == this.b) {
                arrayList.add(umVar);
            }
        }
        return arrayList;
    }

    public int b() {
        return this.b;
    }
}
