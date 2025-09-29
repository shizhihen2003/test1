package defpackage;

/* loaded from: classes2.dex */
public class od2 extends l {
    public final nd2 a = new nd2();

    public static class a extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            if (xj1Var.c() >= 4) {
                return af.c();
            }
            int iD = xj1Var.d();
            CharSequence line = xj1Var.getLine();
            return od2.j(line, iD) ? af.d(new od2()).b(line.length()) : af.c();
        }
    }

    public static boolean j(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i4++;
                } else if (cCharAt == '-') {
                    i2++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i3++;
                }
            }
            i++;
        }
        return (i2 >= 3 && i3 == 0 && i4 == 0) || (i3 >= 3 && i2 == 0 && i4 == 0) || (i4 >= 3 && i2 == 0 && i3 == 0);
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        return re.d();
    }

    @Override // defpackage.ue
    public pe g() {
        return this.a;
    }
}
