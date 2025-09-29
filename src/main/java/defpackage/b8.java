package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class b8 implements zf1 {
    public static final b8 a = new b8();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        if (obj == null) {
            ev0Var.k.F(d22.WriteNullStringAsEmpty);
        } else {
            ev0Var.y(obj.toString());
        }
    }
}
