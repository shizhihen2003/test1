package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import defpackage.e42;

/* loaded from: classes.dex */
public abstract class e {
    public static final e42 a = new e42();

    public static boolean b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Class c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        e42 e42Var = a;
        e42 e42Var2 = (e42) e42Var.get(classLoader);
        if (e42Var2 == null) {
            e42Var2 = new e42();
            e42Var.put(classLoader, e42Var2);
        }
        Class cls = (Class) e42Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        e42Var2.put(str, cls2);
        return cls2;
    }

    public static Class d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.l("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.l("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    public abstract Fragment a(ClassLoader classLoader, String str);
}
