package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class uq1 implements vf1 {
    public final Class a;

    public uq1(Class cls) {
        this.a = cls;
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        try {
            df2.a(this.a.newInstance());
            return r00Var.v(null, obj);
        } catch (Exception unused) {
            throw new ou0("craete instance error");
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }
}
