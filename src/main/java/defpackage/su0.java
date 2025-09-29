package defpackage;

import java.io.IOException;
import java.io.NotActiveException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public class su0 extends ju0 implements Map, Cloneable, Serializable, InvocationHandler {
    private static final long serialVersionUID = 1;
    public final Map n;

    public static class a extends ObjectInputStream {
        public static Field[] a;
        public static volatile boolean b;

        public a(ObjectInputStream objectInputStream) throws IllegalAccessException, IllegalArgumentException {
            super(objectInputStream);
            int i = 0;
            while (true) {
                try {
                    Field[] fieldArr = a;
                    if (i >= fieldArr.length) {
                        return;
                    }
                    Field field = fieldArr[i];
                    field.set(this, field.get(objectInputStream));
                    i++;
                } catch (IllegalAccessException unused) {
                    b = true;
                    return;
                }
            }
        }

        public static void a() {
            if (a != null || b) {
                return;
            }
            try {
                Field[] declaredFields = ObjectInputStream.class.getDeclaredFields();
                String[] strArr = {"bin", "passHandle", "handles", "curContext"};
                Field[] fieldArr = new Field[4];
                for (int i = 0; i < 4; i++) {
                    Field fieldW = bh2.W(ObjectInputStream.class, strArr[i], declaredFields);
                    fieldW.setAccessible(true);
                    fieldArr[i] = fieldW;
                }
                a = fieldArr;
            } catch (Throwable unused) {
                b = true;
            }
        }

        @Override // java.io.ObjectInputStream
        public void readStreamHeader() {
        }

        @Override // java.io.ObjectInputStream
        public Class resolveClass(ObjectStreamClass objectStreamClass) throws Throwable {
            String name = objectStreamClass.getName();
            if (name.length() > 2) {
                int iLastIndexOf = name.lastIndexOf(91);
                if (iLastIndexOf != -1) {
                    name = name.substring(iLastIndexOf + 1);
                }
                if (name.length() > 2 && name.charAt(0) == 'L' && name.charAt(name.length() - 1) == ';') {
                    name = name.substring(1, name.length() - 1);
                }
                if (bh2.Q(name) == null) {
                    wj1.y.i(name, null, cc0.SupportAutoType.a);
                }
            }
            return super.resolveClass(objectStreamClass);
        }

        @Override // java.io.ObjectInputStream
        public Class resolveProxyClass(String[] strArr) {
            for (String str : strArr) {
                if (bh2.Q(str) == null) {
                    wj1.y.h(str, null);
                }
            }
            return super.resolveProxyClass(strArr);
        }
    }

    public su0() {
        this(16, false);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        a.a();
        if (a.a != null && !a.b) {
            try {
                new a(objectInputStream).defaultReadObject();
                return;
            } catch (NotActiveException unused) {
            }
        }
        objectInputStream.defaultReadObject();
        for (Map.Entry entry : this.n.entrySet()) {
            Object key = entry.getKey();
            if (key != null) {
                wj1.y.g(key.getClass());
            }
            Object value = entry.getValue();
            if (value != null) {
                wj1.y.g(value.getClass());
            }
        }
    }

    public ku0 A(String str) {
        Object obj = this.n.get(str);
        return obj instanceof ku0 ? (ku0) obj : obj instanceof List ? new ku0((List) obj) : obj instanceof String ? (ku0) ju0.i((String) obj) : (ku0) ju0.p(obj);
    }

    public su0 B(String str) {
        Object obj = this.n.get(str);
        return obj instanceof su0 ? (su0) obj : obj instanceof Map ? new su0((Map) obj) : obj instanceof String ? ju0.l((String) obj) : (su0) ju0.p(obj);
    }

    public Object C(String str, Class cls) {
        return bh2.u(this.n.get(str), cls);
    }

    public String D(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // java.util.Map
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public Object put(String str, Object obj) {
        return this.n.put(str, obj);
    }

    public Object F(Class cls, wj1 wj1Var, int i) {
        return cls == Map.class ? this : (cls != Object.class || containsKey(ju0.c)) ? bh2.v(this, cls, wj1Var) : this;
    }

    @Override // java.util.Map
    public void clear() {
        this.n.clear();
    }

    public Object clone() {
        return new su0(this.n instanceof LinkedHashMap ? new LinkedHashMap(this.n) : new HashMap(this.n));
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        boolean zContainsKey = this.n.containsKey(obj);
        return !zContainsKey ? ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) ? this.n.containsKey(obj.toString()) : zContainsKey : zContainsKey;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.n.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return this.n.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.n.equals(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        Object obj2 = this.n.get(obj);
        return obj2 == null ? ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID)) ? this.n.get(obj.toString()) : obj2 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.n.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        String strName = null;
        if (parameterTypes.length == 1) {
            if (method.getName().equals("equals")) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() != Void.TYPE) {
                throw new ou0("illegal setter");
            }
            pu0 pu0Var = (pu0) bh2.O(method, pu0.class);
            String strName2 = (pu0Var == null || pu0Var.name().length() == 0) ? null : pu0Var.name();
            if (strName2 == null) {
                String name = method.getName();
                if (!name.startsWith("set")) {
                    throw new ou0("illegal setter");
                }
                String strSubstring = name.substring(3);
                if (strSubstring.length() == 0) {
                    throw new ou0("illegal setter");
                }
                strName2 = Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            this.n.put(strName2, objArr[0]);
            return null;
        }
        if (parameterTypes.length != 0) {
            throw new UnsupportedOperationException(method.toGenericString());
        }
        if (method.getReturnType() == Void.TYPE) {
            throw new ou0("illegal getter");
        }
        pu0 pu0Var2 = (pu0) bh2.O(method, pu0.class);
        if (pu0Var2 != null && pu0Var2.name().length() != 0) {
            strName = pu0Var2.name();
        }
        if (strName == null) {
            String name2 = method.getName();
            if (name2.startsWith("get")) {
                String strSubstring2 = name2.substring(3);
                if (strSubstring2.length() == 0) {
                    throw new ou0("illegal getter");
                }
                strName = Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1);
            } else {
                if (!name2.startsWith("is")) {
                    if (name2.startsWith("hashCode")) {
                        return Integer.valueOf(hashCode());
                    }
                    if (name2.startsWith("toString")) {
                        return toString();
                    }
                    throw new ou0("illegal getter");
                }
                String strSubstring3 = name2.substring(2);
                if (strSubstring3.length() == 0) {
                    throw new ou0("illegal getter");
                }
                strName = Character.toLowerCase(strSubstring3.charAt(0)) + strSubstring3.substring(1);
            }
        }
        return bh2.h(this.n.get(strName), method.getGenericReturnType(), wj1.s());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.n.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.n.keySet();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        this.n.putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return this.n.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.n.size();
    }

    @Override // java.util.Map
    public Collection values() {
        return this.n.values();
    }

    public su0 x(String str, Object obj) {
        this.n.put(str, obj);
        return this;
    }

    public Boolean y(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return bh2.k(obj);
    }

    public Map z() {
        return this.n;
    }

    public su0(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("map is null.");
        }
        this.n = map;
    }

    public su0(boolean z) {
        this(16, z);
    }

    public su0(int i) {
        this(i, false);
    }

    public su0(int i, boolean z) {
        if (z) {
            this.n = new LinkedHashMap(i);
        } else {
            this.n = new HashMap(i);
        }
    }
}
