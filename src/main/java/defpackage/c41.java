package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;

/* loaded from: classes3.dex */
public abstract class c41 {
    public static volatile int a;
    public static final l82 b = new l82();
    public static final wc1 c = new wc1();
    public static boolean d = ek2.f("slf4j.detectLoggerNameMismatch");
    public static final String[] e = {"1.6", "1.7"};
    public static String f = "org/slf4j/impl/StaticLoggerBinder.class";

    public static final void a() {
        Set setF;
        try {
            if (l()) {
                setF = null;
            } else {
                setF = f();
                s(setF);
            }
            StaticLoggerBinder.getSingleton();
            a = 3;
            r(setF);
            g();
            p();
            b.b();
        } catch (Exception e2) {
            e(e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        } catch (NoClassDefFoundError e3) {
            if (!m(e3.getMessage())) {
                e(e3);
                throw e3;
            }
            a = 4;
            ek2.c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            ek2.c("Defaulting to no-operation (NOP) logger implementation");
            ek2.c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                a = 2;
                ek2.c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                ek2.c("Your binding is version 1.5.5 or earlier.");
                ek2.c("Upgrade your binding to version 1.6.x.");
            }
            throw e4;
        }
    }

    public static void b(m82 m82Var, int i) {
        if (m82Var.a().j()) {
            c(i);
        } else {
            if (m82Var.a().k()) {
                return;
            }
            d();
        }
    }

    public static void c(int i) {
        ek2.c("A number (" + i + ") of logging calls during the initialization phase have been intercepted and are");
        ek2.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        ek2.c("See also http://www.slf4j.org/codes.html#replay");
    }

    public static void d() {
        ek2.c("The following set of substitute loggers may have been accessed");
        ek2.c("during the initialization phase. Logging calls during this");
        ek2.c("phase were not honored. However, subsequent logging calls to these");
        ek2.c("loggers will work as normally expected.");
        ek2.c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    public static void e(Throwable th) {
        a = 2;
        ek2.d("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static Set f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = c41.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f) : classLoader.getResources(f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e2) {
            ek2.d("Error getting resources from path", e2);
        }
        return linkedHashSet;
    }

    public static void g() {
        l82 l82Var = b;
        synchronized (l82Var) {
            try {
                l82Var.e();
                for (k82 k82Var : l82Var.d()) {
                    k82Var.n(j(k82Var.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ILoggerFactory h() {
        if (a == 0) {
            synchronized (c41.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        o();
                    }
                } finally {
                }
            }
        }
        int i = a;
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i == 4) {
            return c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static a41 i(Class cls) {
        Class clsA;
        a41 a41VarJ = j(cls.getName());
        if (d && (clsA = ek2.a()) != null && n(cls, clsA)) {
            ek2.c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", a41VarJ.getName(), clsA.getName()));
            ek2.c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return a41VarJ;
    }

    public static a41 j(String str) {
        return h().a(str);
    }

    public static boolean k(Set set) {
        return set.size() > 1;
    }

    public static boolean l() {
        String strG = ek2.g("java.vendor.url");
        if (strG == null) {
            return false;
        }
        return strG.toLowerCase().contains("android");
    }

    public static boolean m(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    public static boolean n(Class cls, Class cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    public static final void o() {
        a();
        if (a == 3) {
            t();
        }
    }

    public static void p() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        LinkedBlockingQueue linkedBlockingQueueC = b.c();
        int size = linkedBlockingQueueC.size();
        ArrayList<m82> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueueC.drainTo(arrayList, 128) != 0) {
            for (m82 m82Var : arrayList) {
                q(m82Var);
                int i2 = i + 1;
                if (i == 0) {
                    b(m82Var, size);
                }
                i = i2;
            }
            arrayList.clear();
        }
    }

    public static void q(m82 m82Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (m82Var == null) {
            return;
        }
        k82 k82VarA = m82Var.a();
        String name = k82VarA.getName();
        if (k82VarA.l()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (k82VarA.k()) {
            return;
        }
        if (k82VarA.j()) {
            k82VarA.m(m82Var);
        } else {
            ek2.c(name);
        }
    }

    public static void r(Set set) {
        if (set == null || !k(set)) {
            return;
        }
        ek2.c("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    public static void s(Set set) {
        if (k(set)) {
            ek2.c("Class path contains multiple SLF4J bindings.");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ek2.c("Found binding in [" + ((URL) it.next()) + "]");
            }
            ek2.c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static final void t() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z = false;
            for (String str2 : e) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            ek2.c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(e).toString());
            ek2.c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            ek2.d("Unexpected problem occured during version sanity check", th);
        }
    }
}
