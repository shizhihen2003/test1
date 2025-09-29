package defpackage;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class df0 {

    public static final class a extends hx {
        public Object a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public int e;

        public a(fx fxVar) {
            super(fxVar);
        }

        @Override // defpackage.fc
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return df0.c(null, null, false, this);
        }
    }

    public static final Object b(af0 af0Var, fv1 fv1Var, fx fxVar) throws Throwable {
        Object objC = c(af0Var, fv1Var, true, fxVar);
        return objC == ut0.c() ? objC : pi2.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:20:0x004d), top: B:48:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [af0] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0095 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.af0 r6, defpackage.fv1 r7, boolean r8, defpackage.fx r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof df0.a
            if (r0 == 0) goto L13
            r0 = r9
            df0$a r0 = (df0.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            df0$a r0 = new df0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.d
            java.lang.Object r1 = defpackage.st0.c()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            boolean r6 = r0.c
            java.lang.Object r7 = r0.b
            fv1 r7 = (defpackage.fv1) r7
            java.lang.Object r8 = r0.a
            af0 r8 = (defpackage.af0) r8
            defpackage.oy1.b(r9)     // Catch: java.lang.Throwable -> L39
        L35:
            r5 = r8
            r8 = r6
            r6 = r5
            goto L5d
        L39:
            r8 = move-exception
            goto L9c
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            boolean r6 = r0.c
            java.lang.Object r7 = r0.b
            fv1 r7 = (defpackage.fv1) r7
            java.lang.Object r8 = r0.a
            af0 r8 = (defpackage.af0) r8
            defpackage.oy1.b(r9)     // Catch: java.lang.Throwable -> L39
            ar r9 = (defpackage.ar) r9     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r9.i()     // Catch: java.lang.Throwable -> L39
            goto L6f
        L57:
            defpackage.oy1.b(r9)
            defpackage.bf0.d(r6)
        L5d:
            r0.a = r6     // Catch: java.lang.Throwable -> L98
            r0.b = r7     // Catch: java.lang.Throwable -> L98
            r0.c = r8     // Catch: java.lang.Throwable -> L98
            r0.e = r4     // Catch: java.lang.Throwable -> L98
            java.lang.Object r9 = r7.d(r0)     // Catch: java.lang.Throwable -> L98
            if (r9 != r1) goto L6c
            return r1
        L6c:
            r5 = r8
            r8 = r6
            r6 = r5
        L6f:
            boolean r2 = defpackage.ar.g(r9)     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L85
            java.lang.Throwable r8 = defpackage.ar.d(r9)     // Catch: java.lang.Throwable -> L39
            if (r8 != 0) goto L84
            if (r6 == 0) goto L81
            r6 = 0
            defpackage.br.a(r7, r6)
        L81:
            pi2 r6 = defpackage.pi2.a
            return r6
        L84:
            throw r8     // Catch: java.lang.Throwable -> L39
        L85:
            java.lang.Object r9 = defpackage.ar.e(r9)     // Catch: java.lang.Throwable -> L39
            r0.a = r8     // Catch: java.lang.Throwable -> L39
            r0.b = r7     // Catch: java.lang.Throwable -> L39
            r0.c = r6     // Catch: java.lang.Throwable -> L39
            r0.e = r3     // Catch: java.lang.Throwable -> L39
            java.lang.Object r9 = r8.emit(r9, r0)     // Catch: java.lang.Throwable -> L39
            if (r9 != r1) goto L35
            return r1
        L98:
            r6 = move-exception
            r5 = r8
            r8 = r6
            r6 = r5
        L9c:
            throw r8     // Catch: java.lang.Throwable -> L9d
        L9d:
            r9 = move-exception
            if (r6 == 0) goto La3
            defpackage.br.a(r7, r8)
        La3:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df0.c(af0, fv1, boolean, fx):java.lang.Object");
    }
}
