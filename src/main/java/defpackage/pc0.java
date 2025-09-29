package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;

/* loaded from: classes.dex */
public class pc0 implements Comparable {
    public final String a;
    public final Method b;
    public final Field c;
    public int d;
    public final Class e;
    public final Type f;
    public final Class g;
    public final boolean i;
    public final int j;
    public final int m;
    public final String n;
    public final pu0 p;
    public final pu0 q;
    public final boolean r;
    public final boolean s;
    public final char[] t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final String x;
    public final String[] y;
    public final long z;

    public pc0(String str, Class cls, Class cls2, Type type, Field field, int i, int i2, int i3) throws SecurityException {
        this.d = 0;
        i = i < 0 ? 0 : i;
        this.a = str;
        this.g = cls;
        this.e = cls2;
        this.f = type;
        this.b = null;
        this.c = field;
        this.d = i;
        this.j = i2;
        this.m = i3;
        this.u = cls2.isEnum();
        if (field != null) {
            int modifiers = field.getModifiers();
            this.r = true;
            this.s = Modifier.isTransient(modifiers);
        } else {
            this.s = false;
            this.r = false;
        }
        this.t = b();
        if (field != null) {
            bh2.L0(field);
        }
        this.n = "";
        pu0 pu0Var = field == null ? null : (pu0) bh2.N(field, pu0.class);
        this.p = pu0Var;
        this.q = null;
        this.i = false;
        this.v = false;
        this.w = false;
        this.x = null;
        this.y = new String[0];
        this.z = m(str, pu0Var);
    }

    public static boolean e(Type[] typeArr, Map map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < typeArr.length; i++) {
            Type type = typeArr[i];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (e(actualTypeArguments, map)) {
                    typeArr[i] = ah2.b(new qj1(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z = true;
                }
            } else if ((type instanceof TypeVariable) && map.containsKey(type)) {
                typeArr[i] = (Type) map.get(type);
                z = true;
            }
        }
        return z;
    }

    public static boolean f(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < typeArr.length; i++) {
            Type type = typeArr[i];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (f(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i] = ah2.b(new qj1(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z = true;
                }
            } else if (type instanceof TypeVariable) {
                for (int i2 = 0; i2 < typeVariableArr.length; i2++) {
                    if (type.equals(typeVariableArr[i2])) {
                        typeArr[i] = typeArr2[i2];
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static Type h(Class cls, Type type, Type type2) {
        return i(cls, type, type2, null);
    }

    public static Type i(Class cls, Type type, Type type2, Map map) {
        TypeVariable<Class<?>>[] typeParameters;
        ParameterizedType parameterizedType;
        if (cls != null && type != null) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type typeI = i(cls, type, genericComponentType, map);
                return genericComponentType != typeI ? Array.newInstance((Class<?>) bh2.P(typeI), 0).getClass() : type2;
            }
            if (!bh2.o0(type)) {
                return type2;
            }
            if (type2 instanceof TypeVariable) {
                ParameterizedType parameterizedType2 = (ParameterizedType) bh2.Y(type);
                TypeVariable typeVariable = (TypeVariable) type2;
                TypeVariable[] typeParameters2 = bh2.P(parameterizedType2).getTypeParameters();
                for (int i = 0; i < typeParameters2.length; i++) {
                    if (typeParameters2[i].getName().equals(typeVariable.getName())) {
                        return parameterizedType2.getActualTypeArguments()[i];
                    }
                }
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                boolean zE = e(actualTypeArguments, map);
                if (!zE) {
                    if (type instanceof ParameterizedType) {
                        parameterizedType = (ParameterizedType) type;
                        typeParameters = cls.getTypeParameters();
                    } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                        parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
                        typeParameters = cls.getSuperclass().getTypeParameters();
                    } else {
                        typeParameters = type.getClass().getTypeParameters();
                        parameterizedType = parameterizedType3;
                    }
                    zE = f(actualTypeArguments, typeParameters, parameterizedType.getActualTypeArguments());
                }
                if (zE) {
                    return ah2.b(new qj1(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType()));
                }
            }
        }
        return type2;
    }

    public static Type k(Class cls, Type type, TypeVariable typeVariable) {
        Type[] actualTypeArguments;
        Class cls2 = typeVariable.getGenericDeclaration() instanceof Class ? (Class) typeVariable.getGenericDeclaration() : null;
        if (cls2 == cls) {
            actualTypeArguments = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments() : null;
        } else {
            Type[] typeArr = null;
            while (cls != null && cls != Object.class && cls != cls2) {
                Type genericSuperclass = cls.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    Type[] actualTypeArguments2 = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    f(actualTypeArguments2, cls.getTypeParameters(), typeArr);
                    typeArr = actualTypeArguments2;
                }
                cls = cls.getSuperclass();
            }
            actualTypeArguments = typeArr;
        }
        if (actualTypeArguments == null || cls2 == null) {
            return null;
        }
        TypeVariable[] typeParameters = cls2.getTypeParameters();
        for (int i = 0; i < typeParameters.length; i++) {
            if (typeVariable.equals(typeParameters[i])) {
                return actualTypeArguments[i];
            }
        }
        return null;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(pc0 pc0Var) {
        Method method = pc0Var.b;
        if (method != null && this.b != null && method.isBridge() && !this.b.isBridge() && pc0Var.b.getName().equals(this.b.getName())) {
            return 1;
        }
        int i = this.d;
        int i2 = pc0Var.d;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int iCompareTo = this.a.compareTo(pc0Var.a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Class<?> clsG = g();
        Class<?> clsG2 = pc0Var.g();
        if (clsG != null && clsG2 != null && clsG != clsG2) {
            if (clsG.isAssignableFrom(clsG2)) {
                return -1;
            }
            if (clsG2.isAssignableFrom(clsG)) {
                return 1;
            }
        }
        Field field = this.c;
        boolean z = false;
        boolean z2 = field != null && field.getType() == this.e;
        Field field2 = pc0Var.c;
        if (field2 != null && field2.getType() == pc0Var.e) {
            z = true;
        }
        if (z2 && !z) {
            return 1;
        }
        if (z && !z2) {
            return -1;
        }
        if (pc0Var.e.isPrimitive() && !this.e.isPrimitive()) {
            return 1;
        }
        if (this.e.isPrimitive() && !pc0Var.e.isPrimitive()) {
            return -1;
        }
        if (pc0Var.e.getName().startsWith("java.") && !this.e.getName().startsWith("java.")) {
            return 1;
        }
        if (!this.e.getName().startsWith("java.") || pc0Var.e.getName().startsWith("java.")) {
            return this.e.getName().compareTo(pc0Var.e.getName());
        }
        return -1;
    }

    public char[] b() {
        int length = this.a.length();
        char[] cArr = new char[length + 3];
        String str = this.a;
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = '\"';
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        return cArr;
    }

    public Object c(Object obj) {
        Method method = this.b;
        return method != null ? method.invoke(obj, new Object[0]) : this.c.get(obj);
    }

    public pu0 d() {
        pu0 pu0Var = this.p;
        return pu0Var != null ? pu0Var : this.q;
    }

    public Class g() {
        Method method = this.b;
        if (method != null) {
            return method.getDeclaringClass();
        }
        Field field = this.c;
        if (field != null) {
            return field.getDeclaringClass();
        }
        return null;
    }

    public String j() {
        return this.x;
    }

    public Member l() {
        Method method = this.b;
        return method != null ? method : this.c;
    }

    public final long m(String str, pu0 pu0Var) {
        return (pu0Var == null || pu0Var.name().length() == 0) ? bh2.J(str) : bh2.K(str);
    }

    public void n(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.b;
        if (method != null) {
            method.invoke(obj, obj2);
        } else {
            this.c.set(obj, obj2);
        }
    }

    public void o() throws SecurityException {
        Method method = this.b;
        if (method != null) {
            bh2.L0(method);
        } else {
            bh2.L0(this.c);
        }
    }

    public String toString() {
        return this.a;
    }

    public pc0(String str, Method method, Field field, Class cls, Type type, int i, int i2, int i3, pu0 pu0Var, pu0 pu0Var2, String str2) {
        this(str, method, field, cls, type, i, i2, i3, pu0Var, pu0Var2, str2, null);
    }

    public pc0(String str, Method method, Field field, Class cls, Type type, int i, int i2, int i3, pu0 pu0Var, pu0 pu0Var2, String str2, Map map) throws SecurityException {
        boolean zJsonDirect;
        boolean zIsFinal;
        Class<?> cls2;
        Type type2;
        Type typeK;
        Class<?> cls3;
        Class<?> cls4;
        Type genericReturnType;
        Class<?> returnType;
        Type type3;
        boolean z = false;
        this.d = 0;
        if (field != null) {
            String name = field.getName();
            if (name.equals(str)) {
                str = name;
            }
        }
        i = i < 0 ? 0 : i;
        this.a = str;
        this.b = method;
        this.c = field;
        this.d = i;
        this.j = i2;
        this.m = i3;
        this.p = pu0Var;
        this.q = pu0Var2;
        if (field != null) {
            int modifiers = field.getModifiers();
            this.r = (modifiers & 1) != 0 || method == null;
            this.s = Modifier.isTransient(modifiers) || bh2.x0(method);
        } else {
            this.r = false;
            this.s = bh2.x0(method);
        }
        if (str2 == null || str2.length() <= 0) {
            this.n = "";
        } else {
            this.n = str2;
        }
        pu0 pu0VarD = d();
        this.z = m(str, pu0VarD);
        if (pu0VarD != null) {
            String str3 = pu0VarD.format();
            str = str3.trim().length() != 0 ? str3 : null;
            zJsonDirect = pu0VarD.jsonDirect();
            this.w = pu0VarD.unwrapped();
            this.y = pu0VarD.alternateNames();
        } else {
            this.w = false;
            this.y = new String[0];
            zJsonDirect = false;
        }
        this.x = str;
        this.t = b();
        if (method != null) {
            bh2.L0(method);
        }
        if (field != null) {
            bh2.L0(field);
        }
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                cls4 = parameterTypes[0];
                type3 = method.getGenericParameterTypes()[0];
            } else if (parameterTypes.length == 2 && (cls3 = parameterTypes[0]) == String.class && parameterTypes[1] == Object.class) {
                cls4 = cls3;
                type3 = cls3;
            } else {
                zIsFinal = true;
                returnType = method.getReturnType();
                genericReturnType = method.getGenericReturnType();
                this.g = method.getDeclaringClass();
                cls2 = returnType;
                type2 = genericReturnType;
            }
            zIsFinal = false;
            returnType = cls4;
            genericReturnType = type3;
            this.g = method.getDeclaringClass();
            cls2 = returnType;
            type2 = genericReturnType;
        } else {
            Class<?> type4 = field.getType();
            Type genericType = field.getGenericType();
            this.g = field.getDeclaringClass();
            zIsFinal = Modifier.isFinal(field.getModifiers());
            cls2 = type4;
            type2 = genericType;
        }
        this.i = zIsFinal;
        if (zJsonDirect && cls2 == String.class) {
            z = true;
        }
        this.v = z;
        if (cls != null && cls2 == Object.class && (type2 instanceof TypeVariable) && (typeK = k(cls, type, (TypeVariable) type2)) != null) {
            this.e = bh2.P(typeK);
            this.f = typeK;
            this.u = cls2.isEnum();
            return;
        }
        boolean z2 = type2 instanceof Class;
        Class<?> cls5 = cls2;
        Type type5 = type2;
        if (!z2) {
            Type typeI = i(cls, type == null ? cls : type, type2, map);
            Class<?> clsP = cls2;
            if (typeI != type2) {
                if (typeI instanceof ParameterizedType) {
                    clsP = bh2.P(typeI);
                } else {
                    clsP = cls2;
                    if (typeI instanceof Class) {
                        clsP = bh2.P(typeI);
                    }
                }
            }
            type5 = typeI;
            cls5 = clsP;
        }
        this.f = type5;
        this.e = cls5;
        this.u = cls5.isEnum();
    }
}
