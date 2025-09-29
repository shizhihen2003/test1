package defpackage;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class g extends ClassLoader {
    public static Map b = new HashMap();
    public static ProtectionDomain a = (ProtectionDomain) AccessController.doPrivileged(new a());

    public static class a implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        public Object run() {
            return g.class.getProtectionDomain();
        }
    }

    static {
        Class[] clsArr = {ju0.class, su0.class, ku0.class, xu0.class, lu0.class, ou0.class, yu0.class, zu0.class, fv0.class, jv0.class, ah2.class, pc0.class, bh2.class, pn0.class, eo0.class, qj1.class, lv0.class, zf1.class, mv0.class, b22.class, y12.class, ev0.class, c22.class, a22.class, t01.class, s01.class, ex.class, h3.class, id.class, xc1.class, qq1.class, sq1.class, kk2.class, d22.class, ax.class, x12.class, z12.class, kv0.class, wj1.class, r00.class, qu0.class, ru0.class, tj1.class, gv0.class, ia2.class, cc0.class, bv0.class, av0.class, nb.class, vf1.class, gb0.class, fb0.class, jb0.class, gd.class, oc0.class, n00.class};
        for (int i = 0; i < 56; i++) {
            Class cls = clsArr[i];
            b.put(cls.getName(), cls);
        }
    }

    public g() {
        super(b());
    }

    public static ClassLoader b() throws ClassNotFoundException {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(ju0.class.getName());
                return contextClassLoader;
            } catch (ClassNotFoundException unused) {
            }
        }
        return ju0.class.getClassLoader();
    }

    public Class a(String str, byte[] bArr, int i, int i2) {
        return defineClass(str, bArr, i, i2, a);
    }

    public boolean c(Class cls) {
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        for (ClassLoader parent = this; parent != null; parent = parent.getParent()) {
            if (parent == classLoader) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str, boolean z) {
        Class cls = (Class) b.get(str);
        return cls != null ? cls : super.loadClass(str, z);
    }

    public g(ClassLoader classLoader) {
        super(classLoader);
    }
}
