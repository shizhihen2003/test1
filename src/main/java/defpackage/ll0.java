package defpackage;

/* loaded from: classes2.dex */
public class ll0 extends l {
    public final kl0 a;
    public final String b;

    public static class a extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            CharSequence charSequenceB;
            if (xj1Var.c() >= yj1.a) {
                return af.c();
            }
            CharSequence line = xj1Var.getLine();
            int iD = xj1Var.d();
            ll0 ll0VarK = ll0.k(line, iD);
            if (ll0VarK != null) {
                return af.d(ll0VarK).b(line.length());
            }
            int iL = ll0.l(line, iD);
            return (iL <= 0 || (charSequenceB = i91Var.b()) == null) ? af.c() : af.d(new ll0(iL, charSequenceB.toString())).b(line.length()).e();
        }
    }

    public ll0(int i, String str) {
        kl0 kl0Var = new kl0();
        this.a = kl0Var;
        kl0Var.o(i);
        this.b = str;
    }

    public static ll0 k(CharSequence charSequence, int i) {
        int iK = yj1.k('#', charSequence, i, charSequence.length()) - i;
        if (iK == 0 || iK > 6) {
            return null;
        }
        int i2 = i + iK;
        if (i2 >= charSequence.length()) {
            return new ll0(iK, "");
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iN = yj1.n(charSequence, charSequence.length() - 1, i2);
        int iL = yj1.l('#', charSequence, iN, i2);
        int iN2 = yj1.n(charSequence, iL, i2);
        return iN2 != iL ? new ll0(iK, charSequence.subSequence(i2, iN2 + 1).toString()) : new ll0(iK, charSequence.subSequence(i2, iN + 1).toString());
    }

    public static int l(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '-') {
            if (cCharAt != '=') {
                return 0;
            }
            if (m(charSequence, i + 1, '=')) {
                return 1;
            }
        }
        return m(charSequence, i + 1, '-') ? 2 : 0;
    }

    public static boolean m(CharSequence charSequence, int i, char c) {
        return yj1.m(charSequence, yj1.k(c, charSequence, i, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        return re.d();
    }

    @Override // defpackage.l, defpackage.ue
    public void d(hs0 hs0Var) {
        hs0Var.a(this.b, this.a);
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }
}
