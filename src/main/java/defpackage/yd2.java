package defpackage;

/* loaded from: classes2.dex */
public final class yd2 {
    public final wx a;
    public final Object[] b;
    public final td2[] c;
    public int d;

    public yd2(wx wxVar, int i) {
        this.a = wxVar;
        this.b = new Object[i];
        this.c = new td2[i];
    }

    public final void a(td2 td2Var, Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        td2[] td2VarArr = this.c;
        this.d = i + 1;
        td2VarArr[i] = td2Var;
    }

    public final void b(wx wxVar) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            td2 td2Var = this.c[length];
            rt0.c(td2Var);
            td2Var.p(wxVar, this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
