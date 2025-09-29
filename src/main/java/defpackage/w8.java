package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class w8 implements zf1 {
    public final Class a;
    public final zf1 b;

    public w8(Class cls, zf1 zf1Var) {
        this.a = cls;
        this.b = zf1Var;
    }

    @Override // defpackage.zf1
    public final void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullListAsEmpty);
            return;
        }
        Object[] objArr = (Object[]) obj;
        int length = objArr.length;
        x12 x12Var = ev0Var.r;
        ev0Var.u(x12Var, obj, obj2, 0);
        try {
            c22Var.append('[');
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != 0) {
                    c22Var.append(',');
                }
                Object obj3 = objArr[i2];
                if (obj3 == null) {
                    if (c22Var.i(d22.WriteNullStringAsEmpty) && (obj instanceof String[])) {
                        c22Var.G("");
                    } else {
                        c22Var.append("null");
                    }
                } else if (obj3.getClass() == this.a) {
                    this.b.a(ev0Var, obj3, Integer.valueOf(i2), null, 0);
                } else {
                    ev0Var.o(obj3.getClass()).a(ev0Var, obj3, Integer.valueOf(i2), null, 0);
                }
            }
            c22Var.append(']');
            ev0Var.r = x12Var;
        } catch (Throwable th) {
            ev0Var.r = x12Var;
            throw th;
        }
    }
}
