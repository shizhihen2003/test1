package defpackage;

import android.os.Build;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class j72 {
    public static long a(Collection collection, Collection collection2) {
        if (Build.VERSION.SDK_INT < 33) {
            return -1L;
        }
        if (collection.isEmpty()) {
            return 0L;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (((i22) it.next()).l() == 5) {
                return 0L;
            }
        }
        Iterator it2 = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (it2.hasNext()) {
            nj2 nj2Var = (nj2) it2.next();
            if (nj2Var instanceof no0) {
                return 0L;
            }
            if (nj2Var instanceof yn1) {
                z3 = true;
            } else if (nj2Var instanceof kp0) {
                if (z2) {
                    return 4L;
                }
                z = true;
            } else if (!(nj2Var instanceof kl2)) {
                continue;
            } else {
                if (z) {
                    return 4L;
                }
                z2 = true;
            }
        }
        if (z) {
            return 2L;
        }
        if (z2) {
            return 3L;
        }
        return !z3 ? 0L : 1L;
    }
}
