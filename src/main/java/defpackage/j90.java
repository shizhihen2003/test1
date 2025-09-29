package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes.dex */
public class j90 implements vf1 {
    public final Class a;
    public final Enum[] b;
    public final Enum[] c;
    public long[] d;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j90(java.lang.Class r22) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j90.<init>(java.lang.Class):void");
    }

    public Enum a(long j) {
        int iBinarySearch;
        if (this.b != null && (iBinarySearch = Arrays.binarySearch(this.d, j)) >= 0) {
            return this.b[iBinarySearch];
        }
        return null;
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        try {
            qu0 qu0Var = r00Var.f;
            int iA = qu0Var.A();
            if (iA == 2) {
                int iL = qu0Var.l();
                qu0Var.o(16);
                if (iL >= 0) {
                    Enum[] enumArr = this.c;
                    if (iL < enumArr.length) {
                        return enumArr[iL];
                    }
                }
                throw new ou0("parse enum " + this.a.getName() + " error, value : " + iL);
            }
            if (iA != 4) {
                if (iA == 8) {
                    qu0Var.o(16);
                    return null;
                }
                throw new ou0("parse enum " + this.a.getName() + " error, value : " + r00Var.u());
            }
            String strT = qu0Var.t();
            qu0Var.o(16);
            if (strT.length() == 0) {
                return null;
            }
            long j = -3750763034362895579L;
            long j2 = -3750763034362895579L;
            for (int i = 0; i < strT.length(); i++) {
                int iCharAt = strT.charAt(i);
                long j3 = j ^ iCharAt;
                if (iCharAt >= 65 && iCharAt <= 90) {
                    iCharAt += 32;
                }
                j = j3 * 1099511628211L;
                j2 = (j2 ^ iCharAt) * 1099511628211L;
            }
            Enum enumA = a(j);
            if (enumA == null && j2 != j) {
                enumA = a(j2);
            }
            if (enumA == null && qu0Var.B(cc0.ErrorOnEnumNotMatch)) {
                throw new ou0("not match enum value, " + this.a.getName() + " : " + strT);
            }
            return enumA;
        } catch (ou0 e) {
            throw e;
        } catch (Exception e2) {
            throw new ou0(e2.getMessage(), e2);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 2;
    }

    public Enum d(int i) {
        return this.c[i];
    }
}
