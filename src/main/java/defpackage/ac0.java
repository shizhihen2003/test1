package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

/* loaded from: classes2.dex */
public final class ac0 {
    public static final ac0 a = new ac0();

    public final Object a(String str, ClassLoader classLoader, Class cls) throws ClassNotFoundException {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    public final List b(Class cls, ClassLoader classLoader) {
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            return vt.R(ServiceLoader.load(cls, classLoader));
        }
    }

    public final List c() {
        b71 b71Var;
        if (!bc0.a()) {
            return b(b71.class, b71.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            b71 b71Var2 = null;
            try {
                b71Var = (b71) b71.class.cast(Class.forName("d4", true, b71.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                b71Var = null;
            }
            if (b71Var != null) {
                arrayList.add(b71Var);
            }
            try {
                b71Var2 = (b71) b71.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, b71.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (b71Var2 == null) {
                return arrayList;
            }
            arrayList.add(b71Var2);
            return arrayList;
        } catch (Throwable unused3) {
            return b(b71.class, b71.class.getClassLoader());
        }
    }

    public final List d(Class cls, ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        rt0.e(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            st.t(arrayList, a.e((URL) it.next()));
        }
        Set setU = vt.U(arrayList);
        if (!(!setU.isEmpty())) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
        }
        ArrayList arrayList2 = new ArrayList(ot.p(setU, 10));
        Iterator it2 = setU.iterator();
        while (it2.hasNext()) {
            arrayList2.add(a.a((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }

    public final List e(URL url) throws IOException {
        BufferedReader bufferedReader;
        String string = url.toString();
        if (!z72.B(string, "jar", false, 2, null)) {
            bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List listF = a.f(bufferedReader);
                ss.a(bufferedReader, null);
                return listF;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        }
        String strE0 = a82.E0(a82.x0(string, "jar:file:", null, 2, null), '!', null, 2, null);
        String strX0 = a82.x0(string, "!/", null, 2, null);
        JarFile jarFile = new JarFile(strE0, false);
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strX0)), "UTF-8"));
            try {
                List listF2 = a.f(bufferedReader);
                ss.a(bufferedReader, null);
                jarFile.close();
                return listF2;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    jarFile.close();
                    throw th3;
                } catch (Throwable th4) {
                    ea0.a(th2, th4);
                    throw th2;
                }
            }
        }
    }

    public final List f(BufferedReader bufferedReader) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return vt.R(linkedHashSet);
            }
            String string = a82.G0(a82.F0(line, "#", null, 2, null)).toString();
            for (int i = 0; i < string.length(); i++) {
                char cCharAt = string.charAt(i);
                if (cCharAt != '.' && !Character.isJavaIdentifierPart(cCharAt)) {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + string).toString());
                }
            }
            if (string.length() > 0) {
                linkedHashSet.add(string);
            }
        }
    }
}
