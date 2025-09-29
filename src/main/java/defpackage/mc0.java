package defpackage;

/* loaded from: classes2.dex */
public class mc0 extends l {
    public final lc0 a;
    public String b;
    public StringBuilder c;

    public static class a extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            int iC = xj1Var.c();
            if (iC >= yj1.a) {
                return af.c();
            }
            int iD = xj1Var.d();
            mc0 mc0VarK = mc0.k(xj1Var.getLine(), iD, iC);
            return mc0VarK != null ? af.d(mc0VarK).b(iD + mc0VarK.a.p()) : af.c();
        }
    }

    public mc0(char c, int i, int i2) {
        lc0 lc0Var = new lc0();
        this.a = lc0Var;
        this.c = new StringBuilder();
        lc0Var.s(c);
        lc0Var.u(i);
        lc0Var.t(i2);
    }

    public static mc0 k(CharSequence charSequence, int i, int i2) {
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < length; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '`') {
                i3++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i4++;
            }
        }
        if (i3 >= 3 && i4 == 0) {
            if (yj1.b('`', charSequence, i + i3) != -1) {
                return null;
            }
            return new mc0('`', i3, i2);
        }
        if (i4 < 3 || i3 != 0) {
            return null;
        }
        return new mc0('~', i4, i2);
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        int iD = xj1Var.d();
        int iA = xj1Var.a();
        CharSequence line = xj1Var.getLine();
        if (xj1Var.c() < yj1.a && l(line, iD)) {
            return re.c();
        }
        int length = line.length();
        for (int iO = this.a.o(); iO > 0 && iA < length && line.charAt(iA) == ' '; iO--) {
            iA++;
        }
        return re.b(iA);
    }

    @Override // defpackage.l, defpackage.ue
    public void c() {
        this.a.v(r90.e(this.b.trim()));
        this.a.w(this.c.toString());
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }

    @Override // defpackage.l, defpackage.ue
    public void h(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
        } else {
            this.c.append(charSequence);
            this.c.append('\n');
        }
    }

    public final boolean l(CharSequence charSequence, int i) {
        char cN = this.a.n();
        int iP = this.a.p();
        int iK = yj1.k(cN, charSequence, i, charSequence.length()) - i;
        return iK >= iP && yj1.m(charSequence, i + iK, charSequence.length()) == charSequence.length();
    }
}
