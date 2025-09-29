package defpackage;

/* loaded from: classes2.dex */
public class xe extends l {
    public final we a = new we();

    public static class a extends m {
        @Override // defpackage.ve
        public af a(xj1 xj1Var, i91 i91Var) {
            int iD = xj1Var.d();
            if (!xe.k(xj1Var, iD)) {
                return af.c();
            }
            int column = xj1Var.getColumn() + xj1Var.c();
            int i = column + 1;
            if (yj1.i(xj1Var.getLine(), iD + 1)) {
                i = column + 2;
            }
            return af.d(new xe()).a(i);
        }
    }

    public static boolean k(xj1 xj1Var, int i) {
        CharSequence line = xj1Var.getLine();
        return xj1Var.c() < yj1.a && i < line.length() && line.charAt(i) == '>';
    }

    @Override // defpackage.l, defpackage.ue
    public boolean a() {
        return true;
    }

    @Override // defpackage.ue
    public re b(xj1 xj1Var) {
        int iD = xj1Var.d();
        if (!k(xj1Var, iD)) {
            return re.d();
        }
        int column = xj1Var.getColumn() + xj1Var.c();
        int i = column + 1;
        if (yj1.i(xj1Var.getLine(), iD + 1)) {
            i = column + 2;
        }
        return re.a(i);
    }

    @Override // defpackage.l, defpackage.ue
    public boolean f(pe peVar) {
        return true;
    }

    @Override // defpackage.ue
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public we g() {
        return this.a;
    }
}
