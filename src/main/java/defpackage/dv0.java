package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class dv0 implements zf1 {
    public static dv0 a = new dv0();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        cv0 cv0Var = (cv0) obj;
        if (cv0Var == null) {
            ev0Var.z();
        } else {
            cv0Var.a(ev0Var, obj2, type, i);
        }
    }
}
