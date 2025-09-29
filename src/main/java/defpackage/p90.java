package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Enumeration;

/* loaded from: classes.dex */
public class p90 implements zf1 {
    public static p90 a = new p90();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        c22 c22Var = ev0Var.k;
        if (obj == null) {
            c22Var.F(d22.WriteNullListAsEmpty);
            return;
        }
        int i2 = 0;
        Type type2 = (c22Var.i(d22.WriteClassName) && (type instanceof ParameterizedType)) ? ((ParameterizedType) type).getActualTypeArguments()[0] : null;
        Enumeration enumeration = (Enumeration) obj;
        x12 x12Var = ev0Var.r;
        ev0Var.u(x12Var, obj, obj2, 0);
        try {
            c22Var.append('[');
            while (enumeration.hasMoreElements()) {
                Object objNextElement = enumeration.nextElement();
                int i3 = i2 + 1;
                if (i2 != 0) {
                    c22Var.append(',');
                }
                if (objNextElement == null) {
                    c22Var.D();
                } else {
                    ev0Var.o(objNextElement.getClass()).a(ev0Var, objNextElement, Integer.valueOf(i2), type2, 0);
                }
                i2 = i3;
            }
            c22Var.append(']');
            ev0Var.r = x12Var;
        } catch (Throwable th) {
            ev0Var.r = x12Var;
            throw th;
        }
    }
}
