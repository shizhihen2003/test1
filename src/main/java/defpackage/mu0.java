package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class mu0 implements zf1 {
    public static mu0 a = new mu0();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.D();
        } else {
            c22Var.write(((lu0) obj).e());
        }
    }
}
