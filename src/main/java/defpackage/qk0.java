package defpackage;

import defpackage.aw;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class qk0 {
    public static po2 a(aw awVar, int i, ArrayList arrayList, po2 po2Var) {
        int iW1;
        int i2 = i == 0 ? awVar.S0 : awVar.T0;
        if (i2 != -1 && (po2Var == null || i2 != po2Var.b)) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                po2 po2Var2 = (po2) arrayList.get(i3);
                if (po2Var2.c() == i2) {
                    if (po2Var != null) {
                        po2Var.g(i, po2Var2);
                        arrayList.remove(po2Var);
                    }
                    po2Var = po2Var2;
                } else {
                    i3++;
                }
            }
        } else if (i2 != -1) {
            return po2Var;
        }
        if (po2Var == null) {
            if ((awVar instanceof ql0) && (iW1 = ((ql0) awVar).w1(i)) != -1) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    po2 po2Var3 = (po2) arrayList.get(i4);
                    if (po2Var3.c() == iW1) {
                        po2Var = po2Var3;
                        break;
                    }
                    i4++;
                }
            }
            if (po2Var == null) {
                po2Var = new po2(i);
            }
            arrayList.add(po2Var);
        }
        if (po2Var.a(awVar)) {
            if (awVar instanceof uk0) {
                uk0 uk0Var = (uk0) awVar;
                uk0Var.v1().c(uk0Var.w1() == 0 ? 1 : 0, arrayList, po2Var);
            }
            if (i == 0) {
                awVar.S0 = po2Var.c();
                awVar.Q.c(i, arrayList, po2Var);
                awVar.S.c(i, arrayList, po2Var);
            } else {
                awVar.T0 = po2Var.c();
                awVar.R.c(i, arrayList, po2Var);
                awVar.U.c(i, arrayList, po2Var);
                awVar.T.c(i, arrayList, po2Var);
            }
            awVar.X.c(i, arrayList, po2Var);
        }
        return po2Var;
    }

    public static po2 b(ArrayList arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            po2 po2Var = (po2) arrayList.get(i2);
            if (i == po2Var.b) {
                return po2Var;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0348  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(defpackage.bw r16, fd.b r17) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk0.c(bw, fd$b):boolean");
    }

    public static boolean d(aw.b bVar, aw.b bVar2, aw.b bVar3, aw.b bVar4) {
        aw.b bVar5;
        aw.b bVar6;
        aw.b bVar7 = aw.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = aw.b.WRAP_CONTENT) || (bVar3 == aw.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = aw.b.WRAP_CONTENT) || (bVar4 == aw.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
