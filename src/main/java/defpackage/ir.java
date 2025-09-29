package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class ir implements zf1, vf1 {
    public static final ir a = new ir();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        Character ch = (Character) obj;
        if (ch == null) {
            c22Var.G("");
        } else if (ch.charValue() == 0) {
            c22Var.G("\u0000");
        } else {
            c22Var.G(ch.toString());
        }
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        Object objU = r00Var.u();
        if (objU == null) {
            return null;
        }
        return bh2.n(objU);
    }

    @Override // defpackage.vf1
    public int c() {
        return 4;
    }
}
