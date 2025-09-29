package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class tu0 implements zf1 {
    public static final tu0 a = new tu0();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws NoSuchFieldException, SecurityException {
        c22 c22Var = ev0Var.k;
        g81 g81Var = g81.j;
        try {
            Field declaredField = obj.getClass().getDeclaredField("map");
            if (Modifier.isPrivate(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
            }
            g81Var.a(ev0Var, declaredField.get(obj), obj2, type, i);
        } catch (Exception unused) {
            c22Var.D();
        }
    }
}
