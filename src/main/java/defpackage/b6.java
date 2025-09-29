package defpackage;

import cn.leancloud.im.v2.LCIMMessageStorage;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;

/* loaded from: classes.dex */
public class b6 implements zf1 {
    public static volatile Class a = null;
    public static volatile boolean b = false;
    public static volatile Method c;
    public static volatile Method d;
    public static b6 e = new b6();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ou0 ou0Var;
        Class<?>[] interfaces = obj.getClass().getInterfaces();
        if (interfaces.length == 1 && interfaces[0].isAnnotation()) {
            Class<?> cls = interfaces[0];
            if (a == null && !b) {
                try {
                    a = Class.forName("sun.reflect.annotation.AnnotationType");
                } finally {
                }
            }
            if (a == null) {
                throw new ou0("not support Type Annotation.");
            }
            if (c == null && !b) {
                try {
                    c = a.getMethod("getInstance", Class.class);
                } finally {
                }
            }
            if (d == null && !b) {
                try {
                    d = a.getMethod(LCIMMessageStorage.COLUMN_MEMBERS, new Class[0]);
                } finally {
                }
            }
            if (c == null || b) {
                throw new ou0("not support Type Annotation.");
            }
            try {
                Object objInvoke = null;
                try {
                    Map map = (Map) d.invoke(c.invoke(null, cls), new Object[0]);
                    su0 su0Var = new su0(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        try {
                            objInvoke = ((Method) entry.getValue()).invoke(obj, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException unused) {
                        }
                        su0Var.put((String) entry.getKey(), ju0.p(objInvoke));
                    }
                    ev0Var.x(su0Var);
                } finally {
                }
            } finally {
            }
        }
    }
}
