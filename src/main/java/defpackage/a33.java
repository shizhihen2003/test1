package defpackage;

import java.util.HashMap;
import okhttp3.internal.ws.WebSocketProtocol;

/* loaded from: classes.dex */
public final class a33 {
    public HashMap a = new HashMap();
    public long b = 0;

    public static long a(int i, int i2) {
        return (i2 & WebSocketProtocol.PAYLOAD_SHORT_MAX) | ((i & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32);
    }

    public final long b(b33 b33Var) {
        int iA;
        int iB;
        long jA;
        if (b33Var == null || !b33Var.p) {
            return 0L;
        }
        HashMap map = this.a;
        int i = b33Var.k;
        if (i == 1) {
            iA = b33Var.a();
            iB = b33Var.b();
            jA = a(iA, iB);
        } else if (i != 2) {
            if (i != 3 && i != 4) {
                jA = 0;
            }
            iA = b33Var.a();
            iB = b33Var.b();
            jA = a(iA, iB);
        } else {
            iA = b33Var.c();
            iB = b33Var.d();
            jA = a(iA, iB);
        }
        b33 b33Var2 = (b33) map.get(Long.valueOf(jA));
        if (b33Var2 == null) {
            b33Var.m = o33.o();
            map.put(Long.valueOf(jA), b33Var);
            return 0L;
        }
        if (b33Var2.e() != b33Var.e()) {
            b33Var.m = o33.o();
            map.put(Long.valueOf(jA), b33Var);
            return 0L;
        }
        b33Var.m = b33Var2.m;
        map.put(Long.valueOf(jA), b33Var);
        return (o33.o() - b33Var2.m) / 1000;
    }

    public final void c() {
        this.a.clear();
        this.b = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (r13 != 4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (r12 != 4) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.ArrayList r15) {
        /*
            r14 = this;
            if (r15 == 0) goto La9
            long r0 = defpackage.o33.o()
            long r2 = r14.b
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L18
            long r2 = r0 - r2
            r6 = 60000(0xea60, double:2.9644E-319)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 >= 0) goto L18
            return
        L18:
            java.util.HashMap r2 = r14.a
            int r3 = r15.size()
            r6 = 0
            r7 = r6
        L20:
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            if (r7 >= r3) goto L69
            java.lang.Object r12 = r15.get(r7)
            b33 r12 = (defpackage.b33) r12
            boolean r13 = r12.p
            if (r13 == 0) goto L66
            int r13 = r12.k
            if (r13 == r11) goto L44
            if (r13 == r10) goto L3b
            if (r13 == r9) goto L44
            if (r13 == r8) goto L44
            goto L49
        L3b:
            int r4 = r12.h
            int r5 = r12.i
        L3f:
            long r4 = a(r4, r5)
            goto L49
        L44:
            int r4 = r12.c
            int r5 = r12.d
            goto L3f
        L49:
            java.lang.Long r8 = java.lang.Long.valueOf(r4)
            java.lang.Object r8 = r2.get(r8)
            b33 r8 = (defpackage.b33) r8
            if (r8 == 0) goto L66
            int r9 = r8.e()
            int r10 = r12.e()
            if (r9 != r10) goto L64
            long r8 = r8.m
            r12.m = r8
            goto L66
        L64:
            r12.m = r0
        L66:
            int r7 = r7 + 1
            goto L20
        L69:
            r2.clear()
            int r3 = r15.size()
        L70:
            if (r6 >= r3) goto La7
            java.lang.Object r7 = r15.get(r6)
            b33 r7 = (defpackage.b33) r7
            boolean r12 = r7.p
            if (r12 == 0) goto La4
            int r12 = r7.k
            if (r12 == r11) goto L94
            if (r12 == r10) goto L87
            if (r12 == r9) goto L94
            if (r12 == r8) goto L94
            goto L9d
        L87:
            int r4 = r7.c()
            int r5 = r7.d()
        L8f:
            long r4 = a(r4, r5)
            goto L9d
        L94:
            int r4 = r7.a()
            int r5 = r7.b()
            goto L8f
        L9d:
            java.lang.Long r12 = java.lang.Long.valueOf(r4)
            r2.put(r12, r7)
        La4:
            int r6 = r6 + 1
            goto L70
        La7:
            r14.b = r0
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a33.d(java.util.ArrayList):void");
    }
}
