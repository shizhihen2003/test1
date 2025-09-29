package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class y82 {
    public final List a = new ArrayList();

    public static void b(List list, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(list, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public boolean a(z82 z82Var) {
        return this.a.add(z82Var);
    }

    public final List c(int i) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i, new int[i], 0);
        return arrayList;
    }

    public boolean d(List list) {
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() > this.a.size()) {
            return false;
        }
        for (int[] iArr : c(this.a.size())) {
            boolean zE = true;
            for (int i = 0; i < this.a.size() && (iArr[i] >= list.size() || ((zE = zE & ((z82) this.a.get(i)).e((z82) list.get(iArr[i]))))); i++) {
            }
            if (zE) {
                return true;
            }
        }
        return false;
    }
}
