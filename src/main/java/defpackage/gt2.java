package defpackage;

/* loaded from: classes.dex */
public final class gt2 extends et2 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0047 A[EDGE_INSN: B:36:0x0047->B:25:0x0047 BREAK  A[LOOP:0: B:12:0x0016->B:24:0x0044], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0044 A[SYNTHETIC] */
    @Override // defpackage.et2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.ArrayList a(int r8, boolean r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.LinkedList r0 = r7.a     // Catch: java.lang.Throwable -> L4b
            r1 = 0
            if (r0 != 0) goto L8
            monitor-exit(r7)
            return r1
        L8:
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L49
            if (r0 > 0) goto Lf
            r8 = r0
        Lf:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L49
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L49
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r0) goto L47
            java.util.LinkedList r5 = r7.a     // Catch: java.lang.Throwable -> L49
            java.lang.Object r5 = r5.get(r3)     // Catch: java.lang.Throwable -> L49
            it2 r5 = (defpackage.it2) r5     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L44
            int r6 = r5.a     // Catch: java.lang.Throwable -> L49
            if (r9 == 0) goto L37
            if (r6 != 0) goto L42
            r2.add(r5)     // Catch: java.lang.Throwable -> L49
            java.util.LinkedList r5 = r7.a     // Catch: java.lang.Throwable -> L49
            r5.remove(r3)     // Catch: java.lang.Throwable -> L49
        L30:
            int r0 = r0 + (-1)
            int r3 = r3 + (-1)
            int r4 = r4 + 1
            goto L42
        L37:
            if (r6 >= 0) goto L42
            r2.add(r5)     // Catch: java.lang.Throwable -> L49
            java.util.LinkedList r5 = r7.a     // Catch: java.lang.Throwable -> L49
            r5.remove(r3)     // Catch: java.lang.Throwable -> L49
            goto L30
        L42:
            if (r4 >= r8) goto L47
        L44:
            int r3 = r3 + 1
            goto L16
        L47:
            monitor-exit(r7)
            return r2
        L49:
            monitor-exit(r7)
            return r1
        L4b:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt2.a(int, boolean):java.util.ArrayList");
    }
}
