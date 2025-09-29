package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class i90 implements vf1 {
    public final Method a;
    public final Class b;

    public i90(Method method) {
        this.a = method;
        this.b = method.getParameterTypes()[0];
    }

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        try {
            return this.a.invoke(null, r00Var.F(this.b));
        } catch (IllegalAccessException e) {
            throw new ou0("parse enum error", e);
        } catch (InvocationTargetException e2) {
            throw new ou0("parse enum error", e2);
        }
    }

    @Override // defpackage.vf1
    public int c() {
        return 0;
    }
}
