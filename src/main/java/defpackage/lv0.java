package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class lv0 {
    public final Class a;
    public final Class b;
    public final Constructor c;
    public final Constructor d;
    public final Method e;
    public final Method f;
    public final int g;
    public final pc0[] h;
    public final pc0[] i;
    public final int j;
    public final hv0 k;
    public final String l;
    public final String m;
    public String[] n;
    public Type[] o;
    public String[] p;
    public boolean q;
    public Constructor r;

    public lv0(Class cls, Class cls2, Constructor constructor, Constructor constructor2, Method method, Method method2, hv0 hv0Var, List list) throws NoSuchMethodException, SecurityException {
        pu0 pu0Var;
        this.a = cls;
        this.b = cls2;
        this.c = constructor;
        this.d = constructor2;
        this.e = method;
        this.j = bh2.e0(cls);
        this.f = method2;
        this.k = hv0Var;
        if (hv0Var != null) {
            String strTypeName = hv0Var.typeName();
            String strTypeKey = hv0Var.typeKey();
            this.m = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.l = strTypeName;
            } else {
                this.l = cls.getName();
            }
            String[] strArrOrders = hv0Var.orders();
            this.n = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.l = cls.getName();
            this.m = null;
            this.n = null;
        }
        pc0[] pc0VarArr = new pc0[list.size()];
        this.h = pc0VarArr;
        list.toArray(pc0VarArr);
        pc0[] pc0VarArr2 = new pc0[pc0VarArr.length];
        int i = 0;
        if (this.n != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (pc0 pc0Var : pc0VarArr) {
                linkedHashMap.put(pc0Var.a, pc0Var);
            }
            int i2 = 0;
            for (String str : this.n) {
                pc0 pc0Var2 = (pc0) linkedHashMap.get(str);
                if (pc0Var2 != null) {
                    pc0VarArr2[i2] = pc0Var2;
                    linkedHashMap.remove(str);
                    i2++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                pc0VarArr2[i2] = (pc0) it.next();
                i2++;
            }
        } else {
            System.arraycopy(pc0VarArr, 0, pc0VarArr2, 0, pc0VarArr.length);
            Arrays.sort(pc0VarArr2);
        }
        this.i = Arrays.equals(this.h, pc0VarArr2) ? this.h : pc0VarArr2;
        if (constructor != null) {
            this.g = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.g = method.getParameterTypes().length;
        } else {
            this.g = 0;
        }
        if (constructor2 != null) {
            this.o = constructor2.getParameterTypes();
            boolean zS0 = bh2.s0(cls);
            this.q = zS0;
            if (!zS0) {
                if (this.o.length == this.h.length) {
                    while (true) {
                        Type[] typeArr = this.o;
                        if (i >= typeArr.length) {
                            return;
                        }
                        if (typeArr[i] != this.h[i].e) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                this.p = j.f(constructor2);
                return;
            }
            this.p = bh2.Z(cls);
            try {
                this.r = cls.getConstructor(new Class[0]);
            } catch (Throwable unused) {
            }
            Annotation[][] annotationArrC0 = bh2.c0(constructor2);
            for (int i3 = 0; i3 < this.p.length && i3 < annotationArrC0.length; i3++) {
                Annotation[] annotationArr = annotationArrC0[i3];
                int length = annotationArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        pu0Var = null;
                        break;
                    }
                    Annotation annotation = annotationArr[i4];
                    if (annotation instanceof pu0) {
                        pu0Var = (pu0) annotation;
                        break;
                    }
                    i4++;
                }
                if (pu0Var != null) {
                    String strName = pu0Var.name();
                    if (strName.length() > 0) {
                        this.p[i3] = strName;
                    }
                }
            }
        }
    }

    public static boolean a(List list, pc0 pc0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            pc0 pc0Var2 = (pc0) list.get(size);
            if (pc0Var2.a.equals(pc0Var.a) && (!pc0Var2.i || pc0Var.i)) {
                if (pc0Var2.e.isAssignableFrom(pc0Var.e)) {
                    list.set(size, pc0Var);
                    return true;
                }
                if (pc0Var2.compareTo(pc0Var) >= 0) {
                    return false;
                }
                list.set(size, pc0Var);
                return true;
            }
        }
        list.add(pc0Var);
        return true;
    }

    public static lv0 b(Class cls, Type type, rq1 rq1Var) {
        return c(cls, type, rq1Var, false, bh2.b, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06ed A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x084b A[PHI: r6 r7 r23
      0x084b: PHI (r6v7 int) = (r6v6 int), (r6v11 int) binds: [B:347:0x07f6, B:352:0x081b] A[DONT_GENERATE, DONT_INLINE]
      0x084b: PHI (r7v7 int) = (r7v6 int), (r7v11 int) binds: [B:347:0x07f6, B:352:0x081b] A[DONT_GENERATE, DONT_INLINE]
      0x084b: PHI (r23v14 int) = (r23v13 int), (r23v19 int) binds: [B:347:0x07f6, B:352:0x081b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0ba4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.lv0 c(java.lang.Class r53, java.lang.reflect.Type r54, defpackage.rq1 r55, boolean r56, boolean r57, boolean r58) {
        /*
            Method dump skipped, instructions count: 3147
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv0.c(java.lang.Class, java.lang.reflect.Type, rq1, boolean, boolean, boolean):lv0");
    }

    public static Map d(Class cls) {
        Class superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class cls2 = superclass;
            Class cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i])) {
                        map.put(typeParameters[i], (Type) map.get(actualTypeArguments[i]));
                    } else {
                        map.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019 A[EDGE_INSN: B:44:0x0019->B:6:0x0019 BREAK  A[LOOP:1: B:20:0x0055->B:45:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(java.lang.Class r20, java.lang.reflect.Type r21, defpackage.rq1 r22, java.util.List r23, java.lang.reflect.Field[] r24) {
        /*
            r0 = r22
            r1 = r24
            java.util.Map r15 = d(r20)
            int r14 = r1.length
            r16 = 0
            r13 = r16
        Ld:
            if (r13 >= r14) goto Ldc
            r5 = r1[r13]
            int r2 = r5.getModifiers()
            r3 = r2 & 8
            if (r3 == 0) goto L21
        L19:
            r2 = r23
            r17 = r13
            r18 = r14
            goto Ld6
        L21:
            r2 = r2 & 16
            if (r2 == 0) goto L51
            java.lang.Class r2 = r5.getType()
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            boolean r3 = r3.isAssignableFrom(r2)
            if (r3 != 0) goto L51
            java.lang.Class<java.util.Collection> r3 = java.util.Collection.class
            boolean r3 = r3.isAssignableFrom(r2)
            if (r3 != 0) goto L51
            java.lang.Class<java.util.concurrent.atomic.AtomicLong> r3 = java.util.concurrent.atomic.AtomicLong.class
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L51
            java.lang.Class<java.util.concurrent.atomic.AtomicInteger> r3 = java.util.concurrent.atomic.AtomicInteger.class
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L51
            java.lang.Class<java.util.concurrent.atomic.AtomicBoolean> r3 = java.util.concurrent.atomic.AtomicBoolean.class
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L19
        L51:
            java.util.Iterator r2 = r23.iterator()
        L55:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r2.next()
            pc0 r3 = (defpackage.pc0) r3
            java.lang.String r3 = r3.a
            java.lang.String r4 = r5.getName()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L55
            goto L19
        L6e:
            java.lang.String r2 = r5.getName()
            java.lang.Class<pu0> r3 = defpackage.pu0.class
            java.lang.annotation.Annotation r3 = defpackage.bh2.N(r5, r3)
            r12 = r3
            pu0 r12 = (defpackage.pu0) r12
            if (r12 == 0) goto Laa
            boolean r3 = r12.deserialize()
            if (r3 != 0) goto L84
            goto L19
        L84:
            int r3 = r12.ordinal()
            d22[] r4 = r12.serialzeFeatures()
            int r4 = defpackage.d22.d(r4)
            cc0[] r6 = r12.parseFeatures()
            int r6 = defpackage.cc0.c(r6)
            java.lang.String r7 = r12.name()
            int r7 = r7.length()
            if (r7 == 0) goto La6
            java.lang.String r2 = r12.name()
        La6:
            r8 = r3
            r9 = r4
            r10 = r6
            goto Lae
        Laa:
            r8 = r16
            r9 = r8
            r10 = r9
        Lae:
            if (r0 == 0) goto Lb4
            java.lang.String r2 = r0.a(r2)
        Lb4:
            r3 = r2
            pc0 r11 = new pc0
            r4 = 0
            r17 = 0
            r18 = 0
            r2 = r11
            r6 = r20
            r7 = r21
            r19 = r11
            r11 = r17
            r17 = r13
            r13 = r18
            r18 = r14
            r14 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r2 = r23
            r3 = r19
            a(r2, r3)
        Ld6:
            int r13 = r17 + 1
            r14 = r18
            goto Ld
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv0.e(java.lang.Class, java.lang.reflect.Type, rq1, java.util.List, java.lang.reflect.Field[]):void");
    }

    public static Class f(Class cls, hv0 hv0Var) {
        Class clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return bh2.z0("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (hv0Var == null || (clsBuilder = hv0Var.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }

    public static Constructor g(Constructor[] constructorArr) throws NoSuchMethodException, SecurityException {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((nu0) constructor2.getAnnotation(nu0.class)) != null) {
                if (constructor != null) {
                    throw new ou0("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] annotationArrC0 = bh2.c0(constructor3);
            if (annotationArrC0.length != 0) {
                int length = annotationArrC0.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        for (Annotation annotation : annotationArrC0[i]) {
                            if (annotation instanceof pu0) {
                                break;
                            }
                        }
                    } else {
                        if (constructor != null) {
                            throw new ou0("multi-JSONCreator");
                        }
                        constructor = constructor3;
                    }
                    i++;
                }
            }
        }
        return constructor;
    }

    public static Constructor h(Class cls, Constructor[] constructorArr) {
        Constructor constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    public static Method i(Class cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((nu0) bh2.O(method2, nu0.class)) != null) {
                if (method != null) {
                    throw new ou0("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method != null || !z) {
            return method;
        }
        for (Method method3 : methodArr) {
            if (bh2.r0(method3)) {
                return method3;
            }
        }
        return method;
    }

    public static pc0 j(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pc0 pc0Var = (pc0) it.next();
            if (pc0Var.a.equals(str)) {
                return pc0Var;
            }
            Field field = pc0Var.c;
            if (field != null && pc0Var.d() != null && field.getName().equals(str)) {
                return pc0Var;
            }
        }
        return null;
    }
}
