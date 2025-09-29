package defpackage;

/* loaded from: classes2.dex */
public class j21 extends l {
    public final i21 a;
    public boolean b;
    public int c;

    public static class a extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            ue ueVarA = i91Var.a();
            if (xj1Var.c() >= yj1.a) {
                return af.c();
            }
            b bVarN = j21.n(xj1Var.getLine(), xj1Var.d(), xj1Var.getColumn() + xj1Var.c(), i91Var.b() != null);
            if (bVarN == null) {
                return af.c();
            }
            int i = bVarN.b;
            m21 m21Var = new m21(i - xj1Var.getColumn());
            if ((ueVarA instanceof j21) && j21.m((i21) ueVarA.g(), bVarN.a)) {
                return af.d(m21Var).a(i);
            }
            j21 j21Var = new j21(bVarN.a);
            bVarN.a.o(true);
            return af.d(j21Var, m21Var).a(i);
        }
    }

    public static class b {
        public final i21 a;
        public final int b;

        public b(i21 i21Var, int i) {
            this.a = i21Var;
            this.b = i;
        }
    }

    public static class c {
        public final i21 a;
        public final int b;

        public c(i21 i21Var, int i) {
            this.a = i21Var;
            this.b = i;
        }
    }

    public j21(i21 i21Var) {
        this.a = i21Var;
    }

    public static boolean k(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static boolean l(CharSequence charSequence, int i) {
        char cCharAt;
        return i >= charSequence.length() || (cCharAt = charSequence.charAt(i)) == '\t' || cCharAt == ' ';
    }

    public static boolean m(i21 i21Var, i21 i21Var2) {
        if ((i21Var instanceof fg) && (i21Var2 instanceof fg)) {
            return k(Character.valueOf(((fg) i21Var).p()), Character.valueOf(((fg) i21Var2).p()));
        }
        if ((i21Var instanceof ti1) && (i21Var2 instanceof ti1)) {
            return k(Character.valueOf(((ti1) i21Var).p()), Character.valueOf(((ti1) i21Var2).p()));
        }
        return false;
    }

    public static b n(CharSequence charSequence, int i, int i2, boolean z) {
        boolean z2;
        c cVarO = o(charSequence, i);
        if (cVarO == null) {
            return null;
        }
        i21 i21Var = cVarO.a;
        int i3 = cVarO.b;
        int i4 = i2 + (i3 - i);
        int length = charSequence.length();
        int iA = i4;
        while (true) {
            if (i3 >= length) {
                z2 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z2 = true;
                    break;
                }
                iA++;
            } else {
                iA += yj1.a(iA);
            }
            i3++;
        }
        if (z && (((i21Var instanceof ti1) && ((ti1) i21Var).q() != 1) || !z2)) {
            return null;
        }
        if (!z2 || iA - i4 > yj1.a) {
            iA = i4 + 1;
        }
        return new b(i21Var, iA);
    }

    public static c o(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return p(charSequence, i);
        }
        int i2 = i + 1;
        if (!l(charSequence, i2)) {
            return null;
        }
        fg fgVar = new fg();
        fgVar.q(cCharAt);
        return new c(fgVar, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static j21.c p(java.lang.CharSequence r6, int r7) {
        /*
            int r0 = r6.length()
            r1 = 0
            r2 = r7
        L6:
            r3 = 0
            if (r2 >= r0) goto L4b
            char r4 = r6.charAt(r2)
            r5 = 41
            if (r4 == r5) goto L23
            r5 = 46
            if (r4 == r5) goto L23
            switch(r4) {
                case 48: goto L19;
                case 49: goto L19;
                case 50: goto L19;
                case 51: goto L19;
                case 52: goto L19;
                case 53: goto L19;
                case 54: goto L19;
                case 55: goto L19;
                case 56: goto L19;
                case 57: goto L19;
                default: goto L18;
            }
        L18:
            return r3
        L19:
            int r1 = r1 + 1
            r4 = 9
            if (r1 <= r4) goto L20
            return r3
        L20:
            int r2 = r2 + 1
            goto L6
        L23:
            r0 = 1
            if (r1 < r0) goto L4b
            int r0 = r2 + 1
            boolean r1 = l(r6, r0)
            if (r1 == 0) goto L4b
            java.lang.CharSequence r6 = r6.subSequence(r7, r2)
            java.lang.String r6 = r6.toString()
            ti1 r7 = new ti1
            r7.<init>()
            int r6 = java.lang.Integer.parseInt(r6)
            r7.s(r6)
            r7.r(r4)
            j21$c r6 = new j21$c
            r6.<init>(r7, r0)
            return r6
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j21.p(java.lang.CharSequence, int):j21$c");
    }

    @Override // defpackage.l, defpackage.ue
    public boolean a() {
        return true;
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        if (xj1Var.b()) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return re.b(xj1Var.a());
    }

    @Override // defpackage.l, defpackage.ue
    public boolean f(pe peVar) {
        if (!(peVar instanceof l21)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.a.o(false);
            this.b = false;
        }
        return true;
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }
}
