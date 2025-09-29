package defpackage;

import defpackage.zy0;

/* loaded from: classes.dex */
public class a70 {
    public static final zy0.a f = zy0.a.a("ef");
    public static final zy0.a g = zy0.a.a("nm", "v");
    public s4 a;
    public t4 b;
    public t4 c;
    public t4 d;
    public t4 e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.zy0 r6, defpackage.w41 r7) {
        /*
            r5 = this;
            r6.d()
            java.lang.String r0 = ""
        L5:
            boolean r1 = r6.h()
            if (r1 == 0) goto L90
            zy0$a r1 = defpackage.a70.g
            int r1 = r6.r(r1)
            if (r1 == 0) goto L8a
            r2 = 1
            if (r1 == r2) goto L1d
            r6.s()
            r6.t()
            goto L5
        L1d:
            r0.hashCode()
            int r1 = r0.hashCode()
            r3 = 0
            r4 = -1
            switch(r1) {
                case 353103893: goto L55;
                case 397447147: goto L4c;
                case 1041377119: goto L41;
                case 1379387491: goto L36;
                case 1383710113: goto L2b;
                default: goto L29;
            }
        L29:
            r2 = r4
            goto L5f
        L2b:
            java.lang.String r1 = "Softness"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L34
            goto L29
        L34:
            r2 = 4
            goto L5f
        L36:
            java.lang.String r1 = "Shadow Color"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L3f
            goto L29
        L3f:
            r2 = 3
            goto L5f
        L41:
            java.lang.String r1 = "Direction"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L4a
            goto L29
        L4a:
            r2 = 2
            goto L5f
        L4c:
            java.lang.String r1 = "Opacity"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5f
            goto L29
        L55:
            java.lang.String r1 = "Distance"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5e
            goto L29
        L5e:
            r2 = r3
        L5f:
            switch(r2) {
                case 0: goto L82;
                case 1: goto L7b;
                case 2: goto L74;
                case 3: goto L6d;
                case 4: goto L66;
                default: goto L62;
            }
        L62:
            r6.t()
            goto L5
        L66:
            t4 r1 = defpackage.i5.e(r6, r7)
            r5.e = r1
            goto L5
        L6d:
            s4 r1 = defpackage.i5.c(r6, r7)
            r5.a = r1
            goto L5
        L74:
            t4 r1 = defpackage.i5.f(r6, r7, r3)
            r5.c = r1
            goto L5
        L7b:
            t4 r1 = defpackage.i5.f(r6, r7, r3)
            r5.b = r1
            goto L5
        L82:
            t4 r1 = defpackage.i5.e(r6, r7)
            r5.d = r1
            goto L5
        L8a:
            java.lang.String r0 = r6.n()
            goto L5
        L90:
            r6.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a70.a(zy0, w41):void");
    }

    public z60 b(zy0 zy0Var, w41 w41Var) {
        t4 t4Var;
        t4 t4Var2;
        t4 t4Var3;
        t4 t4Var4;
        while (zy0Var.h()) {
            if (zy0Var.r(f) != 0) {
                zy0Var.s();
                zy0Var.t();
            } else {
                zy0Var.b();
                while (zy0Var.h()) {
                    a(zy0Var, w41Var);
                }
                zy0Var.e();
            }
        }
        s4 s4Var = this.a;
        if (s4Var == null || (t4Var = this.b) == null || (t4Var2 = this.c) == null || (t4Var3 = this.d) == null || (t4Var4 = this.e) == null) {
            return null;
        }
        return new z60(s4Var, t4Var, t4Var2, t4Var3, t4Var4);
    }
}
