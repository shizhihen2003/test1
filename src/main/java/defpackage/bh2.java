package defpackage;

import cn.leancloud.LCObject;
import cn.leancloud.websocket.OKWebSocketClient;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.DateUtil;
import com.facebook.react.util.JSStackTrace;
import defpackage.hr;
import defpackage.jt0;
import defpackage.o41;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.sql.Clob;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class bh2 {
    public static volatile Map A;
    public static volatile boolean B;
    public static Class D;
    public static Class P;
    public static Object Q;
    public static boolean R;
    public static boolean b;
    public static boolean c;
    public static Method f;
    public static Method h;
    public static Class j;
    public static Class l;
    public static volatile Class s;
    public static volatile boolean t;
    public static volatile boolean u;
    public static volatile Constructor v;
    public static volatile Method w;
    public static volatile Method x;
    public static volatile Method y;
    public static volatile boolean z;
    public static final Pattern a = Pattern.compile("\\.0*$");
    public static boolean d = true;
    public static boolean e = false;
    public static boolean g = false;
    public static boolean i = false;
    public static boolean k = false;
    public static Class m = null;
    public static boolean n = false;
    public static Class o = null;
    public static boolean p = false;
    public static Method q = null;
    public static boolean r = false;
    public static ConcurrentMap C = new ConcurrentHashMap(256, 0.75f, 1);
    public static boolean E = false;
    public static Class F = null;
    public static boolean G = false;
    public static volatile Class H = null;
    public static volatile boolean I = false;
    public static volatile Class J = null;
    public static volatile Class K = null;
    public static volatile boolean L = false;
    public static volatile Method M = null;
    public static volatile Field N = null;
    public static volatile Object O = null;

    static {
        b = false;
        c = false;
        P = null;
        try {
            b = "true".equals(pn0.g("fastjson.compatibleWithJavaBean"));
            c = "true".equals(pn0.g("fastjson.compatibleWithFieldName"));
        } catch (Throwable unused) {
        }
        try {
            P = Deque.class;
        } catch (Throwable unused2) {
        }
        a();
        R = false;
    }

    public static String A(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static Class A0(String str, ClassLoader classLoader) {
        return B0(str, classLoader, false);
    }

    public static Timestamp B(Object obj) throws NumberFormatException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Calendar) {
            return new Timestamp(((Calendar) obj).getTimeInMillis());
        }
        if (obj instanceof Timestamp) {
            return (Timestamp) obj;
        }
        if (obj instanceof Date) {
            return new Timestamp(((Date) obj).getTime());
        }
        long jD0 = obj instanceof BigDecimal ? D0((BigDecimal) obj) : obj instanceof Number ? ((Number) obj).longValue() : 0L;
        if (obj instanceof String) {
            String strSubstring = (String) obj;
            if (strSubstring.length() == 0 || "null".equals(strSubstring) || "NULL".equals(strSubstring)) {
                return null;
            }
            if (strSubstring.endsWith(".000000000")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 10);
            } else if (strSubstring.endsWith(".000000")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 7);
            }
            if (strSubstring.length() == 29 && strSubstring.charAt(4) == '-' && strSubstring.charAt(7) == '-' && strSubstring.charAt(10) == ' ' && strSubstring.charAt(13) == ':' && strSubstring.charAt(16) == ':' && strSubstring.charAt(19) == '.') {
                return new Timestamp(G0(strSubstring.charAt(0), strSubstring.charAt(1), strSubstring.charAt(2), strSubstring.charAt(3)) - 1900, F0(strSubstring.charAt(5), strSubstring.charAt(6)) - 1, F0(strSubstring.charAt(8), strSubstring.charAt(9)), F0(strSubstring.charAt(11), strSubstring.charAt(12)), F0(strSubstring.charAt(14), strSubstring.charAt(15)), F0(strSubstring.charAt(17), strSubstring.charAt(18)), H0(strSubstring.charAt(20), strSubstring.charAt(21), strSubstring.charAt(22), strSubstring.charAt(23), strSubstring.charAt(24), strSubstring.charAt(25), strSubstring.charAt(26), strSubstring.charAt(27), strSubstring.charAt(28)));
            }
            if (u0(strSubstring)) {
                jD0 = Long.parseLong(strSubstring);
            } else {
                bv0 bv0Var = new bv0(strSubstring);
                if (!bv0Var.N0(false)) {
                    throw new ou0("can not cast to Timestamp, value : " + strSubstring);
                }
                jD0 = bv0Var.Z().getTime().getTime();
            }
        }
        if (jD0 >= 0) {
            return new Timestamp(jD0);
        }
        throw new ou0("can not cast to Timestamp, value : " + obj);
    }

    public static Class B0(String str, ClassLoader classLoader, boolean z2) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() > 198) {
            throw new ou0("illegal className : " + str);
        }
        Class<?> clsLoadClass = (Class) C.get(str);
        if (clsLoadClass != null) {
            return clsLoadClass;
        }
        if (str.charAt(0) == '[') {
            return Array.newInstance((Class<?>) A0(str.substring(1), classLoader), 0).getClass();
        }
        if (str.startsWith("L") && str.endsWith(";")) {
            return A0(str.substring(1, str.length() - 1), classLoader);
        }
        if (classLoader != null) {
            try {
                clsLoadClass = classLoader.loadClass(str);
                if (z2) {
                    C.put(str, clsLoadClass);
                }
                return clsLoadClass;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null && contextClassLoader != classLoader) {
                clsLoadClass = contextClassLoader.loadClass(str);
                if (z2) {
                    C.put(str, clsLoadClass);
                }
                return clsLoadClass;
            }
        } catch (Throwable unused) {
        }
        try {
            clsLoadClass = Class.forName(str);
            if (z2) {
                C.put(str, clsLoadClass);
            }
        } catch (Throwable unused2) {
        }
        return clsLoadClass;
    }

    public static void C(Class cls, Map map, rq1 rq1Var, Map map2, Field[] fieldArr) {
        String strLabel;
        int i2;
        int i3;
        int i4;
        for (Field field : fieldArr) {
            if (!Modifier.isStatic(field.getModifiers())) {
                pu0 pu0Var = (pu0) N(field, pu0.class);
                String name = field.getName();
                if (pu0Var == null) {
                    strLabel = null;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                } else if (pu0Var.serialize()) {
                    int iOrdinal = pu0Var.ordinal();
                    int iD = d22.d(pu0Var.serialzeFeatures());
                    int iC = cc0.c(pu0Var.parseFeatures());
                    if (pu0Var.name().length() != 0) {
                        name = pu0Var.name();
                    }
                    strLabel = pu0Var.label().length() != 0 ? pu0Var.label() : null;
                    i2 = iOrdinal;
                    i3 = iD;
                    i4 = iC;
                }
                if (map == null || (name = (String) map.get(name)) != null) {
                    if (rq1Var != null) {
                        name = rq1Var.a(name);
                    }
                    String str = name;
                    if (!map2.containsKey(str)) {
                        map2.put(str, new pc0(str, null, field, cls, null, i2, i3, i4, null, pu0Var, strLabel));
                    }
                }
            }
        }
    }

    public static long C0(Number number) {
        return number instanceof BigDecimal ? ((BigDecimal) number).longValueExact() : number.longValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x02a5, code lost:
    
        if (r1 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0332, code lost:
    
        if (r2 == null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x045a, code lost:
    
        if (r2 == null) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x04b4, code lost:
    
        if (r0 == null) goto L250;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7 A[PHI: r15 r32 r33
      0x01f7: PHI (r15v14 java.util.LinkedHashMap) = 
      (r15v4 java.util.LinkedHashMap)
      (r15v4 java.util.LinkedHashMap)
      (r15v4 java.util.LinkedHashMap)
      (r15v4 java.util.LinkedHashMap)
      (r15v4 java.util.LinkedHashMap)
      (r15v4 java.util.LinkedHashMap)
      (r15v18 java.util.LinkedHashMap)
     binds: [B:108:0x0231, B:111:0x023a, B:148:0x02c2, B:166:0x0300, B:140:0x02a5, B:116:0x0249, B:99:0x01c7] A[DONT_GENERATE, DONT_INLINE]
      0x01f7: PHI (r32v2 int) = (r32v1 int), (r32v1 int), (r32v1 int), (r32v1 int), (r32v1 int), (r32v1 int), (r32v5 int) binds: [B:108:0x0231, B:111:0x023a, B:148:0x02c2, B:166:0x0300, B:140:0x02a5, B:116:0x0249, B:99:0x01c7] A[DONT_GENERATE, DONT_INLINE]
      0x01f7: PHI (r33v2 java.lang.reflect.Method[]) = 
      (r33v1 java.lang.reflect.Method[])
      (r33v1 java.lang.reflect.Method[])
      (r33v1 java.lang.reflect.Method[])
      (r33v1 java.lang.reflect.Method[])
      (r33v1 java.lang.reflect.Method[])
      (r33v1 java.lang.reflect.Method[])
      (r33v5 java.lang.reflect.Method[])
     binds: [B:108:0x0231, B:111:0x023a, B:148:0x02c2, B:166:0x0300, B:140:0x02a5, B:116:0x0249, B:99:0x01c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03d7 A[PHI: r12
      0x03d7: PHI (r12v5 java.lang.Class) = (r12v4 java.lang.Class), (r12v7 java.lang.Class), (r12v7 java.lang.Class) binds: [B:197:0x03d5, B:231:0x0462, B:242:0x0485] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List D(java.lang.Class r39, defpackage.hv0 r40, java.util.Map r41, java.util.Map r42, boolean r43, defpackage.rq1 r44) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh2.D(java.lang.Class, hv0, java.util.Map, java.util.Map, boolean, rq1):java.util.List");
    }

    public static long D0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0L;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.longValueExact() : bigDecimal.longValue();
    }

    public static List E(Class cls, Map map, boolean z2, rq1 rq1Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            C(superclass, map, rq1Var, linkedHashMap, superclass.getDeclaredFields());
        }
        return X(cls, z2, linkedHashMap);
    }

    public static ParameterizedType E0(Class cls, Type[] typeArr, Map map) {
        int length = typeArr.length;
        Type[] typeArr2 = new Type[length];
        for (int i2 = 0; i2 < length; i2++) {
            typeArr2[i2] = L(typeArr[i2], map);
        }
        return new qj1(typeArr2, null, cls);
    }

    public static Map F(TypeVariable[] typeVariableArr, Type[] typeArr) {
        int length = typeVariableArr.length;
        HashMap map = new HashMap(length);
        for (int i2 = 0; i2 < length; i2++) {
            map.put(typeVariableArr[i2], typeArr[i2]);
        }
        return map;
    }

    public static int F0(char c2, char c3) {
        if (c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9') {
            return -1;
        }
        return ((c2 - '0') * 10) + (c3 - '0');
    }

    public static Collection G(Type type) {
        Class<?> cls;
        Class clsH0 = h0(type);
        if (clsH0 == AbstractCollection.class || clsH0 == Collection.class) {
            return new ArrayList();
        }
        if (clsH0.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (clsH0.isAssignableFrom(LinkedHashSet.class)) {
            return new LinkedHashSet();
        }
        if (clsH0.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        if (clsH0.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (clsH0.isAssignableFrom(EnumSet.class)) {
            return EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
        }
        if (clsH0.isAssignableFrom(Queue.class) || ((cls = P) != null && clsH0.isAssignableFrom(cls))) {
            return new LinkedList();
        }
        try {
            return (Collection) clsH0.newInstance();
        } catch (Exception unused) {
            throw new ou0("create instance error, class " + clsH0.getName());
        }
    }

    public static int G0(char c2, char c3, char c4, char c5) {
        if (c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9' || c5 < '0' || c5 > '9') {
            return -1;
        }
        return ((c2 - '0') * OKWebSocketClient.CODE.NORMAL_CLOSE) + ((c3 - '0') * 100) + ((c4 - '0') * 10) + (c5 - '0');
    }

    public static String H(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static int H0(char c2, char c3, char c4, char c5, char c6, char c7, char c8, char c9, char c10) {
        if (c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9' || c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9' || c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9' || c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            return -1;
        }
        return ((c2 - '0') * 100000000) + ((c3 - '0') * 10000000) + ((c4 - '0') * 1000000) + ((c5 - '0') * 100000) + ((c6 - '0') * 10000) + ((c7 - '0') * OKWebSocketClient.CODE.NORMAL_CLOSE) + ((c8 - '0') * 100) + ((c9 - '0') * 10) + (c10 - '0');
    }

    public static long I(String str) {
        long jCharAt = -3750763034362895579L;
        for (int i2 = 0; i2 < str.length(); i2++) {
            jCharAt = (jCharAt ^ str.charAt(i2)) * 1099511628211L;
        }
        return jCharAt;
    }

    public static Object I0(Type type) {
        Class clsP;
        if (R || (clsP = P(type)) == null) {
            return null;
        }
        String name = clsP.getName();
        if (!"java.util.Optional".equals(name)) {
            return null;
        }
        if (Q == null) {
            try {
                Q = Class.forName(name).getMethod("empty", new Class[0]).invoke(null, new Object[0]);
            } catch (Throwable unused) {
                R = true;
            }
        }
        return Q;
    }

    public static long J(String str) {
        long j2 = -3750763034362895579L;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '_' && cCharAt != '-') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                }
                j2 = (j2 ^ cCharAt) * 1099511628211L;
            }
        }
        return j2;
    }

    public static double J0(String str) {
        double d2;
        double d3;
        int length = str.length();
        if (length > 10) {
            return Double.parseDouble(str);
        }
        long j2 = 0;
        boolean z2 = false;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '-' && i3 == 0) {
                z2 = true;
            } else if (cCharAt == '.') {
                if (i2 != 0) {
                    return Double.parseDouble(str);
                }
                i2 = (length - i3) - 1;
            } else {
                if (cCharAt < '0' || cCharAt > '9') {
                    return Double.parseDouble(str);
                }
                j2 = (j2 * 10) + (cCharAt - '0');
            }
        }
        if (z2) {
            j2 = -j2;
        }
        switch (i2) {
            case 0:
                return j2;
            case 1:
                d2 = j2;
                d3 = 10.0d;
                break;
            case 2:
                d2 = j2;
                d3 = 100.0d;
                break;
            case 3:
                d2 = j2;
                d3 = 1000.0d;
                break;
            case 4:
                d2 = j2;
                d3 = 10000.0d;
                break;
            case 5:
                d2 = j2;
                d3 = 100000.0d;
                break;
            case 6:
                d2 = j2;
                d3 = 1000000.0d;
                break;
            case 7:
                d2 = j2;
                d3 = 1.0E7d;
                break;
            case 8:
                d2 = j2;
                d3 = 1.0E8d;
                break;
            case 9:
                d2 = j2;
                d3 = 1.0E9d;
                break;
            default:
                return Double.parseDouble(str);
        }
        return d2 / d3;
    }

    public static long K(String str) {
        long j2 = -3750763034362895579L;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = (char) (cCharAt + ' ');
            }
            j2 = (j2 ^ cCharAt) * 1099511628211L;
        }
        return j2;
    }

    public static float K0(String str) {
        float f2;
        float f3;
        int length = str.length();
        if (length >= 10) {
            return Float.parseFloat(str);
        }
        long j2 = 0;
        boolean z2 = false;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '-' && i3 == 0) {
                z2 = true;
            } else if (cCharAt == '.') {
                if (i2 != 0) {
                    return Float.parseFloat(str);
                }
                i2 = (length - i3) - 1;
            } else {
                if (cCharAt < '0' || cCharAt > '9') {
                    return Float.parseFloat(str);
                }
                j2 = (j2 * 10) + (cCharAt - '0');
            }
        }
        if (z2) {
            j2 = -j2;
        }
        switch (i2) {
            case 0:
                return j2;
            case 1:
                f2 = j2;
                f3 = 10.0f;
                break;
            case 2:
                f2 = j2;
                f3 = 100.0f;
                break;
            case 3:
                f2 = j2;
                f3 = 1000.0f;
                break;
            case 4:
                f2 = j2;
                f3 = 10000.0f;
                break;
            case 5:
                f2 = j2;
                f3 = 100000.0f;
                break;
            case 6:
                f2 = j2;
                f3 = 1000000.0f;
                break;
            case 7:
                f2 = j2;
                f3 = 1.0E7f;
                break;
            case 8:
                f2 = j2;
                f3 = 1.0E8f;
                break;
            case 9:
                f2 = j2;
                f3 = 1.0E9f;
                break;
            default:
                return Float.parseFloat(str);
        }
        return f2 / f3;
    }

    public static Type L(Type type, Map map) {
        return type instanceof TypeVariable ? (Type) map.get(type) : type instanceof ParameterizedType ? E0(h0(type), ((ParameterizedType) type).getActualTypeArguments(), map) : type instanceof GenericArrayType ? new ui0(L(((GenericArrayType) type).getGenericComponentType(), map)) : type;
    }

    public static void L0(AccessibleObject accessibleObject) throws SecurityException {
        if (d && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (AccessControlException unused) {
                d = false;
            }
        }
    }

    public static Annotation M(Class cls, Class cls2) {
        Annotation annotation = cls.getAnnotation(cls2);
        Type typeH = ju0.h(cls);
        Class cls3 = typeH instanceof Class ? (Class) typeH : null;
        if (cls3 != null) {
            Annotation annotation2 = cls3.getAnnotation(cls2);
            Annotation[] annotations = cls3.getAnnotations();
            if (annotation2 == null && annotations.length > 0) {
                for (Annotation annotation3 : annotations) {
                    annotation2 = annotation3.annotationType().getAnnotation(cls2);
                    if (annotation2 != null) {
                        break;
                    }
                }
            }
            if (annotation2 != null) {
                return annotation2;
            }
        }
        Annotation[] annotations2 = cls.getAnnotations();
        if (annotation == null && annotations2.length > 0) {
            for (Annotation annotation4 : annotations2) {
                annotation = annotation4.annotationType().getAnnotation(cls2);
                if (annotation != null) {
                    break;
                }
            }
        }
        return annotation;
    }

    public static short M0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (short) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.shortValueExact() : bigDecimal.shortValue();
    }

    public static Annotation N(Field field, Class cls) throws NoSuchFieldException {
        Annotation annotation;
        Annotation annotation2 = field.getAnnotation(cls);
        Type typeH = ju0.h(field.getDeclaringClass());
        Field declaredField = null;
        Class superclass = typeH instanceof Class ? (Class) typeH : null;
        if (superclass != null) {
            String name = field.getName();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredField = superclass.getDeclaredField(name);
                    break;
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField != null && (annotation = declaredField.getAnnotation(cls)) != null) {
                return annotation;
            }
        }
        return annotation2;
    }

    public static Locale N0(String str) {
        String[] strArrSplit = str.split("_");
        return strArrSplit.length == 1 ? new Locale(strArrSplit[0]) : strArrSplit.length == 2 ? new Locale(strArrSplit[0], strArrSplit[1]) : new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
    }

    public static Annotation O(Method method, Class cls) throws NoSuchMethodException, SecurityException {
        Annotation annotation;
        Annotation annotation2 = method.getAnnotation(cls);
        Type typeH = ju0.h(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = typeH instanceof Class ? (Class) typeH : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (annotation = declaredMethod.getAnnotation(cls)) != null) {
                return annotation;
            }
        }
        return annotation2;
    }

    public static Type O0(Type type) {
        if (!i) {
            try {
                j = Class.forName("java.util.Optional");
            } catch (Exception unused) {
            } catch (Throwable th) {
                i = true;
                throw th;
            }
            i = true;
        }
        if (!(type instanceof ParameterizedType)) {
            return type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        return parameterizedType.getRawType() == j ? parameterizedType.getActualTypeArguments()[0] : type;
    }

    public static Class P(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return P(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : P(type2);
        }
        if (!(type instanceof WildcardType)) {
            return Object.class;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        return upperBounds.length == 1 ? P(upperBounds[0]) : Object.class;
    }

    public static Class Q(String str) {
        return (Class) C.get(str);
    }

    public static Class R(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return Object.class;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length == 1) {
                type2 = upperBounds[0];
            }
        }
        if (!(type2 instanceof Class)) {
            throw new ou0("can not create ASMParser");
        }
        Class cls = (Class) type2;
        if (Modifier.isPublic(cls.getModifiers())) {
            return cls;
        }
        throw new ou0("can not create ASMParser");
    }

    public static Type S(Class cls) {
        return cls.getName().startsWith("java.") ? Object.class : U(V(cls));
    }

    public static Type T(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (rawType == Collection.class) {
            return j0(actualTypeArguments[0]);
        }
        Class cls = (Class) rawType;
        Map mapF = F(cls.getTypeParameters(), actualTypeArguments);
        Type typeV = V(cls);
        if (!(typeV instanceof ParameterizedType)) {
            return S((Class) typeV);
        }
        Class clsH0 = h0(typeV);
        Type[] actualTypeArguments2 = ((ParameterizedType) typeV).getActualTypeArguments();
        return actualTypeArguments2.length > 0 ? T(E0(clsH0, actualTypeArguments2, mapF)) : S(clsH0);
    }

    public static Type U(Type type) {
        return type instanceof ParameterizedType ? T((ParameterizedType) type) : type instanceof Class ? S((Class) type) : Object.class;
    }

    public static Type V(Class cls) {
        Type type = null;
        for (Type type2 : cls.getGenericInterfaces()) {
            Class clsH0 = h0(type2);
            if (clsH0 == Collection.class) {
                return type2;
            }
            if (Collection.class.isAssignableFrom(clsH0)) {
                type = type2;
            }
        }
        return type == null ? cls.getGenericSuperclass() : type;
    }

    public static Field W(Class cls, String str, Field[] fieldArr) {
        char cCharAt;
        char cCharAt2;
        for (Field field : fieldArr) {
            String name = field.getName();
            if (str.equals(name)) {
                return field;
            }
            if (str.length() > 2 && (cCharAt = str.charAt(0)) >= 'a' && cCharAt <= 'z' && (cCharAt2 = str.charAt(1)) >= 'A' && cCharAt2 <= 'Z' && str.equalsIgnoreCase(name)) {
                return field;
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        return W(superclass, str, superclass.getDeclaredFields());
    }

    public static List X(Class cls, boolean z2, Map map) {
        ArrayList arrayList = new ArrayList();
        hv0 hv0Var = (hv0) M(cls, hv0.class);
        String[] strArrOrders = hv0Var != null ? hv0Var.orders() : null;
        if (strArrOrders == null || strArrOrders.length <= 0) {
            arrayList.addAll(map.values());
            if (z2) {
                Collections.sort(arrayList);
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(arrayList.size());
            for (pc0 pc0Var : map.values()) {
                linkedHashMap.put(pc0Var.a, pc0Var);
            }
            for (String str : strArrOrders) {
                pc0 pc0Var2 = (pc0) linkedHashMap.get(str);
                if (pc0Var2 != null) {
                    arrayList.add(pc0Var2);
                    linkedHashMap.remove(str);
                }
            }
            arrayList.addAll(linkedHashMap.values());
        }
        return arrayList;
    }

    public static Type Y(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? Y(((Class) type).getGenericSuperclass()) : type;
    }

    public static String[] Z(Class cls) {
        if (v == null && !u) {
            try {
                v = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                u = true;
            }
        }
        if (v == null) {
            return null;
        }
        if (w == null && !u) {
            try {
                w = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", new Class[0]);
            } catch (Throwable unused2) {
                u = true;
            }
        }
        if (x == null && !u) {
            try {
                x = iz0.class.getMethod("getParameters", new Class[0]);
            } catch (Throwable unused3) {
                u = true;
            }
        }
        if (y == null && !u) {
            try {
                y = lz0.class.getMethod("getName", new Class[0]);
            } catch (Throwable unused4) {
                u = true;
            }
        }
        if (z) {
            return null;
        }
        try {
            Iterator it = ((Iterable) w.invoke(v.newInstance(cls), new Object[0])).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) x.invoke(next, new Object[0]);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) x.invoke(obj, new Object[0]);
            String[] strArr = new String[list2.size()];
            for (int i2 = 0; i2 < list2.size(); i2++) {
                strArr[i2] = (String) y.invoke(list2.get(i2), new Object[0]);
            }
            return strArr;
        } catch (Throwable th) {
            th.printStackTrace();
            z = true;
            return null;
        }
    }

    public static void a() {
        C.put("byte", Byte.TYPE);
        C.put("short", Short.TYPE);
        C.put("int", Integer.TYPE);
        C.put("long", Long.TYPE);
        C.put("float", Float.TYPE);
        C.put("double", Double.TYPE);
        C.put("boolean", Boolean.TYPE);
        C.put("char", Character.TYPE);
        C.put("[byte", byte[].class);
        C.put("[short", short[].class);
        C.put("[int", int[].class);
        C.put("[long", long[].class);
        C.put("[float", float[].class);
        C.put("[double", double[].class);
        C.put("[boolean", boolean[].class);
        C.put("[char", char[].class);
        C.put("[B", byte[].class);
        C.put("[S", short[].class);
        C.put("[I", int[].class);
        C.put("[J", long[].class);
        C.put("[F", float[].class);
        C.put("[D", double[].class);
        C.put("[C", char[].class);
        C.put("[Z", boolean[].class);
        Class[] clsArr = {Object.class, Cloneable.class, z0("java.lang.AutoCloseable"), Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, HashMap.class, LinkedHashMap.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, LinkedHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, ArrayList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Time.class, java.sql.Date.class, Timestamp.class, SimpleDateFormat.class, su0.class, wu0.class, ku0.class};
        for (int i2 = 0; i2 < 72; i2++) {
            Class cls = clsArr[i2];
            if (cls != null) {
                C.put(cls.getName(), cls);
            }
        }
    }

    public static Constructor a0(Constructor[] constructorArr) {
        return b0(constructorArr, null);
    }

    public static void b(String str, Class cls) {
        C.put(str, cls);
    }

    public static Constructor b0(Constructor[] constructorArr, String[] strArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            if ((strArr == null || parameterTypes.length == strArr.length) && ((parameterTypes.length <= 0 || !parameterTypes[parameterTypes.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker")) && (constructor == null || constructor.getParameterTypes().length < parameterTypes.length))) {
                constructor = constructor2;
            }
        }
        return constructor;
    }

    public static y12 c(Class cls, Map map, rq1 rq1Var) {
        return d(cls, map, rq1Var, false);
    }

    public static Annotation[][] c0(Constructor constructor) throws NoSuchMethodException, SecurityException {
        Annotation[][] parameterAnnotations;
        Constructor declaredConstructor;
        Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
        Type typeH = ju0.h(constructor.getDeclaringClass());
        Constructor constructor2 = null;
        Class cls = typeH instanceof Class ? (Class) typeH : null;
        if (cls != null) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ArrayList arrayList = new ArrayList(2);
            for (Class<?> enclosingClass = cls.getEnclosingClass(); enclosingClass != null; enclosingClass = enclosingClass.getEnclosingClass()) {
                arrayList.add(enclosingClass);
            }
            int size = arrayList.size();
            Class superclass = cls;
            while (true) {
                if (superclass == null || superclass == Object.class) {
                    break;
                }
                try {
                    if (size != 0) {
                        Class<?>[] clsArr = new Class[parameterTypes.length + size];
                        System.arraycopy(parameterTypes, 0, clsArr, size, parameterTypes.length);
                        for (int i2 = size; i2 > 0; i2--) {
                            int i3 = i2 - 1;
                            clsArr[i3] = (Class) arrayList.get(i3);
                        }
                        declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    } else {
                        declaredConstructor = cls.getDeclaredConstructor(parameterTypes);
                    }
                    constructor2 = declaredConstructor;
                } catch (NoSuchMethodException unused) {
                    size--;
                    superclass = superclass.getSuperclass();
                }
            }
            if (constructor2 != null && (parameterAnnotations = constructor2.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    public static y12 d(Class cls, Map map, rq1 rq1Var, boolean z2) {
        rq1 rq1Var2;
        int i2;
        String[] strArr;
        String str;
        String str2;
        List listE;
        hv0 hv0Var = (hv0) M(cls, hv0.class);
        if (hv0Var != null) {
            String[] strArrOrders = hv0Var.orders();
            String strTypeName = hv0Var.typeName();
            if (strTypeName.length() == 0) {
                strTypeName = null;
            }
            rq1 rq1VarNaming = hv0Var.naming();
            if (rq1VarNaming == rq1.NeverUseThisValueExceptDefaultValue) {
                rq1VarNaming = rq1Var;
            }
            int iD = d22.d(hv0Var.serialzeFeatures());
            String strTypeKey = null;
            for (Class superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                hv0 hv0Var2 = (hv0) M(superclass, hv0.class);
                if (hv0Var2 == null) {
                    break;
                }
                strTypeKey = hv0Var2.typeKey();
                if (strTypeKey.length() != 0) {
                    break;
                }
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                hv0 hv0Var3 = (hv0) M(cls2, hv0.class);
                if (hv0Var3 != null) {
                    strTypeKey = hv0Var3.typeKey();
                    if (strTypeKey.length() != 0) {
                        break;
                    }
                }
            }
            str2 = (strTypeKey == null || strTypeKey.length() != 0) ? strTypeKey : null;
            str = strTypeName;
            rq1Var2 = rq1VarNaming;
            i2 = iD;
            strArr = strArrOrders;
        } else {
            rq1Var2 = rq1Var;
            i2 = 0;
            strArr = null;
            str = null;
            str2 = null;
        }
        HashMap map2 = new HashMap();
        wj1.w(cls, map2);
        List listE2 = z2 ? E(cls, map, false, rq1Var2) : D(cls, hv0Var, map, map2, false, rq1Var2);
        pc0[] pc0VarArr = new pc0[listE2.size()];
        listE2.toArray(pc0VarArr);
        if (strArr == null || strArr.length == 0) {
            ArrayList arrayList = new ArrayList(listE2);
            Collections.sort(arrayList);
            listE = arrayList;
        } else {
            listE = z2 ? E(cls, map, true, rq1Var2) : D(cls, hv0Var, map, map2, true, rq1Var2);
        }
        pc0[] pc0VarArr2 = new pc0[listE.size()];
        listE.toArray(pc0VarArr2);
        return new y12(cls, hv0Var, str, str2, i2, pc0VarArr, Arrays.equals(pc0VarArr2, pc0VarArr) ? pc0VarArr : pc0VarArr2);
    }

    public static Annotation[][] d0(Method method) throws NoSuchMethodException, SecurityException {
        Annotation[][] parameterAnnotations;
        Annotation[][] parameterAnnotations2 = method.getParameterAnnotations();
        Type typeH = ju0.h(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = typeH instanceof Class ? (Class) typeH : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (parameterAnnotations = declaredMethod.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    public static byte e(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return (byte) 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.byteValueExact() : bigDecimal.byteValue();
    }

    public static int e0(Class cls) {
        hv0 hv0Var = (hv0) M(cls, hv0.class);
        if (hv0Var == null) {
            return 0;
        }
        return cc0.c(hv0Var.parseFeatures());
    }

    public static Object f(Object obj, Class cls, wj1 wj1Var) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Calendar calendar;
        int i2 = 0;
        if (obj == null) {
            if (cls == Integer.TYPE) {
                return 0;
            }
            if (cls == Long.TYPE) {
                return 0L;
            }
            if (cls == Short.TYPE) {
                return (short) 0;
            }
            if (cls == Byte.TYPE) {
                return (byte) 0;
            }
            if (cls == Float.TYPE) {
                return Float.valueOf(0.0f);
            }
            if (cls == Double.TYPE) {
                return Double.valueOf(0.0d);
            }
            if (cls == Boolean.TYPE) {
                return Boolean.FALSE;
            }
            return null;
        }
        if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        }
        if (cls == obj.getClass()) {
            return obj;
        }
        if (obj instanceof Map) {
            if (cls == Map.class) {
                return obj;
            }
            Map map = (Map) obj;
            return (cls != Object.class || map.containsKey(ju0.c)) ? v(map, cls, wj1Var) : obj;
        }
        if (cls.isArray()) {
            if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                Object objNewInstance = Array.newInstance(cls.getComponentType(), collection.size());
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(objNewInstance, i2, f(it.next(), cls.getComponentType(), wj1Var));
                    i2++;
                }
                return objNewInstance;
            }
            if (cls == byte[].class) {
                return m(obj);
            }
        }
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return k(obj);
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return l(obj);
        }
        if (cls == Character.TYPE || cls == Character.class) {
            return n(obj);
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return x(obj);
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return t(obj);
        }
        if (cls == Long.TYPE || cls == Long.class) {
            return w(obj);
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return s(obj);
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return q(obj);
        }
        if (cls == String.class) {
            return A(obj);
        }
        if (cls == BigDecimal.class) {
            return i(obj);
        }
        if (cls == BigInteger.class) {
            return j(obj);
        }
        if (cls == Date.class) {
            return o(obj);
        }
        if (cls == java.sql.Date.class) {
            return y(obj);
        }
        if (cls == Time.class) {
            return z(obj);
        }
        if (cls == Timestamp.class) {
            return B(obj);
        }
        if (cls.isEnum()) {
            return r(obj, cls, wj1Var);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            Date dateO = o(obj);
            if (cls == Calendar.class) {
                calendar = Calendar.getInstance(ju0.a, ju0.b);
            } else {
                try {
                    calendar = (Calendar) cls.newInstance();
                } catch (Exception e2) {
                    throw new ou0("can not cast to : " + cls.getName(), e2);
                }
            }
            calendar.setTime(dateO);
            return calendar;
        }
        String name = cls.getName();
        if (name.equals("javax.xml.datatype.XMLGregorianCalendar")) {
            Date dateO2 = o(obj);
            Calendar calendar2 = Calendar.getInstance(ju0.a, ju0.b);
            calendar2.setTime(dateO2);
            return jh.b.f(calendar2);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if (cls == Currency.class) {
                return Currency.getInstance(str);
            }
            if (cls == Locale.class) {
                return N0(str);
            }
            if (name.startsWith("java.time.")) {
                return ju0.m(ju0.r(str), cls);
            }
        }
        if (wj1Var.l(cls) != null) {
            return ju0.m(ju0.r(obj), cls);
        }
        throw new ou0("can not cast to : " + cls.getName());
    }

    public static String f0(Map map, String str, String str2, int i2) {
        if (!c || map.containsKey(str2)) {
            return str2;
        }
        String strSubstring = str.substring(i2);
        return map.containsKey(strSubstring) ? strSubstring : str2;
    }

    public static Object g(Object obj, ParameterizedType parameterizedType, wj1 wj1Var) {
        Type rawType = parameterizedType.getRawType();
        if (rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof List) {
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object obj2 = list.get(i2);
                    arrayList.add(type instanceof Class ? (obj2 == null || obj2.getClass() != su0.class) ? f(obj2, (Class) type, wj1Var) : ((su0) obj2).F((Class) type, wj1Var, 0) : h(obj2, type, wj1Var));
                }
                return arrayList;
            }
        }
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == Collection.class || rawType == List.class || rawType == ArrayList.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                Collection hashSet = (rawType == Set.class || rawType == HashSet.class) ? new HashSet() : rawType == TreeSet.class ? new TreeSet() : new ArrayList();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    hashSet.add(type2 instanceof Class ? (next == null || next.getClass() != su0.class) ? f(next, (Class) type2, wj1Var) : ((su0) next).F((Class) type2, wj1Var, 0) : h(next, type2, wj1Var));
                }
                return hashSet;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    map.put(h(entry.getKey(), type3, wj1Var), h(entry.getValue(), type4, wj1Var));
                }
                return map;
            }
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return h(obj, rawType, wj1Var);
        }
        if (rawType == Map.Entry.class && (obj instanceof Map)) {
            Map map2 = (Map) obj;
            if (map2.size() == 1) {
                Map.Entry entry2 = (Map.Entry) map2.entrySet().iterator().next();
                Object value = entry2.getValue();
                if (actualTypeArguments.length == 2 && (value instanceof Map)) {
                    entry2.setValue(h(value, actualTypeArguments[1], wj1Var));
                }
                return entry2;
            }
        }
        if (rawType instanceof Class) {
            if (wj1Var == null) {
                wj1Var = wj1.y;
            }
            vf1 vf1VarO = wj1Var.o(rawType);
            if (vf1VarO != null) {
                return vf1VarO.b(new r00(ju0.r(obj), wj1Var), parameterizedType, null);
            }
        }
        throw new ou0("can not cast to : " + parameterizedType);
    }

    public static String g0(String str) {
        return Character.toLowerCase(str.charAt(3)) + str.substring(4);
    }

    public static Object h(Object obj, Type type, wj1 wj1Var) {
        if (obj == null) {
            return null;
        }
        if (type instanceof Class) {
            return f(obj, (Class) type, wj1Var);
        }
        if (type instanceof ParameterizedType) {
            return g(obj, (ParameterizedType) type, wj1Var);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new ou0("can not cast to : " + type);
    }

    public static Class h0(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return h0(((ParameterizedType) type).getRawType());
        }
        if (!(type instanceof WildcardType)) {
            throw new ou0("TODO");
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        if (upperBounds.length == 1) {
            return h0(upperBounds[0]);
        }
        throw new ou0("TODO");
    }

    public static BigDecimal i(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            Float f2 = (Float) obj;
            if (Float.isNaN(f2.floatValue()) || Float.isInfinite(f2.floatValue())) {
                return null;
            }
        } else if (obj instanceof Double) {
            Double d2 = (Double) obj;
            if (Double.isNaN(d2.doubleValue()) || Double.isInfinite(d2.doubleValue())) {
                return null;
            }
        } else {
            if (obj instanceof BigDecimal) {
                return (BigDecimal) obj;
            }
            if (obj instanceof BigInteger) {
                return new BigDecimal((BigInteger) obj);
            }
            if ((obj instanceof Map) && ((Map) obj).size() == 0) {
                return null;
            }
        }
        String string = obj.toString();
        if (string.length() == 0 || string.equalsIgnoreCase("null")) {
            return null;
        }
        if (string.length() <= 65535) {
            return new BigDecimal(string);
        }
        throw new ou0("decimal overflow");
    }

    public static pu0 i0(Class cls, Method method) throws SecurityException {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= parameterTypes.length) {
                                pu0 pu0Var = (pu0) O(method2, pu0.class);
                                if (pu0Var != null) {
                                    return pu0Var;
                                }
                            } else {
                                if (!parameterTypes2[i2].equals(parameterTypes[i2])) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= parameterTypes3.length) {
                            pu0 pu0Var2 = (pu0) O(method3, pu0.class);
                            if (pu0Var2 != null) {
                                return pu0Var2;
                            }
                        } else {
                            if (!parameterTypes4[i3].equals(parameterTypes3[i3])) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static BigInteger j(Object obj) {
        BigDecimal bigDecimal;
        int iScale;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            Float f2 = (Float) obj;
            if (Float.isNaN(f2.floatValue()) || Float.isInfinite(f2.floatValue())) {
                return null;
            }
            return BigInteger.valueOf(f2.longValue());
        }
        if (obj instanceof Double) {
            Double d2 = (Double) obj;
            if (Double.isNaN(d2.doubleValue()) || Double.isInfinite(d2.doubleValue())) {
                return null;
            }
            return BigInteger.valueOf(d2.longValue());
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof BigDecimal) && (iScale = (bigDecimal = (BigDecimal) obj).scale()) > -1000 && iScale < 1000) {
            return bigDecimal.toBigInteger();
        }
        String string = obj.toString();
        if (string.length() == 0 || string.equalsIgnoreCase("null")) {
            return null;
        }
        if (string.length() <= 65535) {
            return new BigInteger(string);
        }
        throw new ou0("decimal overflow");
    }

    public static Type j0(Type type) {
        if (!(type instanceof WildcardType)) {
            return type;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        return upperBounds.length > 0 ? upperBounds[0] : Object.class;
    }

    public static Boolean k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof BigDecimal) {
            return Boolean.valueOf(k0((BigDecimal) obj) == 1);
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || Constants.ModeFullCloud.equals(str)) {
                return Boolean.TRUE;
            }
            if (com.facebook.hermes.intl.Constants.CASEFIRST_FALSE.equalsIgnoreCase(str) || Constants.ModeFullMix.equals(str)) {
                return Boolean.FALSE;
            }
            if ("Y".equalsIgnoreCase(str) || "T".equals(str)) {
                return Boolean.TRUE;
            }
            if ("F".equalsIgnoreCase(str) || "N".equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new ou0("can not cast to boolean, value : " + obj);
    }

    public static int k0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.intValueExact() : bigDecimal.intValue();
    }

    public static Byte l(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Byte.valueOf(e((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str));
        }
        if (obj instanceof Boolean) {
            return Byte.valueOf(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
        }
        throw new ou0("can not cast to byte, value : " + obj);
    }

    public static boolean l0(Method method) {
        if (method == null) {
            return false;
        }
        if (o == null && !p) {
            try {
                o = Class.forName("javax.persistence.ManyToMany");
            } catch (Throwable unused) {
                p = true;
            }
        }
        if (o != null) {
            return method.isAnnotationPresent(m) || method.isAnnotationPresent(o);
        }
        return false;
    }

    public static byte[] m(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return pn0.b((String) obj);
        }
        throw new ou0("can not cast to byte[], value : " + obj);
    }

    public static boolean m0(Method method) {
        if (method == null) {
            return false;
        }
        if (m == null && !n) {
            try {
                m = Class.forName("javax.persistence.OneToMany");
            } catch (Throwable unused) {
                n = true;
            }
        }
        Class<? extends Annotation> cls = m;
        return cls != null && method.isAnnotationPresent(cls);
    }

    public static Character n(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new ou0("can not cast to char, value : " + obj);
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new ou0("can not cast to char, value : " + obj);
    }

    public static boolean n0(Class cls) {
        if (H == null && !I) {
            try {
                H = Clob.class;
            } catch (Throwable unused) {
                I = true;
            }
        }
        if (H == null) {
            return false;
        }
        return H.isAssignableFrom(cls);
    }

    public static Date o(Object obj) {
        return p(obj, null);
    }

    public static boolean o0(Type type) {
        if (type instanceof ParameterizedType) {
            return true;
        }
        if (!(type instanceof Class)) {
            return false;
        }
        Type genericSuperclass = ((Class) type).getGenericSuperclass();
        return genericSuperclass != Object.class && o0(genericSuperclass);
    }

    public static Date p(Object obj, String str) throws NumberFormatException {
        long j2;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof BigDecimal) {
            return new Date(D0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if ("unixtime".equals(str)) {
                jLongValue *= 1000;
            }
            return new Date(jLongValue);
        }
        if (obj instanceof String) {
            String strSubstring = (String) obj;
            bv0 bv0Var = new bv0(strSubstring);
            try {
                if (bv0Var.N0(false)) {
                    return bv0Var.Z().getTime();
                }
                bv0Var.close();
                if (strSubstring.startsWith("/Date(") && strSubstring.endsWith(")/")) {
                    strSubstring = strSubstring.substring(6, strSubstring.length() - 2);
                }
                if (strSubstring.indexOf(45) > 0 || strSubstring.indexOf(43) > 0 || str != null) {
                    if (str == null) {
                        int length = strSubstring.length();
                        str = (length == ju0.e.length() || (length == 22 && ju0.e.equals("yyyyMMddHHmmssSSSZ"))) ? ju0.e : length == 10 ? DateUtil.DEFAULT_FORMAT_DATE : length == 19 ? "yyyy-MM-dd HH:mm:ss" : (length == 29 && strSubstring.charAt(26) == ':' && strSubstring.charAt(28) == '0') ? "yyyy-MM-dd'T'HH:mm:ss.SSSXXX" : (length == 23 && strSubstring.charAt(19) == ',') ? "yyyy-MM-dd HH:mm:ss,SSS" : "yyyy-MM-dd HH:mm:ss.SSS";
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, ju0.b);
                    simpleDateFormat.setTimeZone(ju0.a);
                    try {
                        return simpleDateFormat.parse(strSubstring);
                    } catch (ParseException unused) {
                        throw new ou0("can not cast to Date, value : " + strSubstring);
                    }
                }
                if (strSubstring.length() == 0) {
                    return null;
                }
                j2 = Long.parseLong(strSubstring);
            } finally {
                bv0Var.close();
            }
        } else {
            j2 = -1;
        }
        if (j2 != -1) {
            return new Date(j2);
        }
        Class<?> cls = obj.getClass();
        if ("oracle.sql.TIMESTAMP".equals(cls.getName())) {
            if (f == null && !e) {
                try {
                    f = cls.getMethod("toJdbc", new Class[0]);
                } catch (NoSuchMethodException unused2) {
                } catch (Throwable th) {
                    e = true;
                    throw th;
                }
                e = true;
            }
            try {
                return (Date) f.invoke(obj, new Object[0]);
            } catch (Exception e2) {
                throw new ou0("can not cast oracle.sql.TIMESTAMP to Date", e2);
            }
        }
        if (!"oracle.sql.DATE".equals(cls.getName())) {
            throw new ou0("can not cast to Date, value : " + obj);
        }
        if (h == null && !g) {
            try {
                h = cls.getMethod("toJdbc", new Class[0]);
            } catch (NoSuchMethodException unused3) {
            } catch (Throwable th2) {
                g = true;
                throw th2;
            }
            g = true;
        }
        try {
            return (Date) h.invoke(obj, new Object[0]);
        } catch (Exception e3) {
            throw new ou0("can not cast oracle.sql.DATE to Date", e3);
        }
    }

    public static boolean p0(Object obj) {
        if (obj == null) {
            return false;
        }
        if (q == null && !r) {
            try {
                q = Class.forName("org.hibernate.Hibernate").getMethod("isInitialized", Object.class);
            } catch (Throwable unused) {
                r = true;
            }
        }
        Method method = q;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(null, obj)).booleanValue();
            } catch (Throwable unused2) {
            }
        }
        return true;
    }

    public static Double q(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
            }
            throw new ou0("can not cast to double, value : " + obj);
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string) || "NULL".equals(string)) {
            return null;
        }
        if (string.indexOf(44) != -1) {
            string = string.replaceAll(",", "");
        }
        return Double.valueOf(Double.parseDouble(string));
    }

    public static boolean q0(Class cls, String str) {
        hv0 hv0Var = (hv0) M(cls, hv0.class);
        if (hv0Var != null) {
            String[] strArrIncludes = hv0Var.includes();
            if (strArrIncludes.length > 0) {
                for (String str2 : strArrIncludes) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : hv0Var.ignores()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        if (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) {
            return false;
        }
        return q0(cls.getSuperclass(), str);
    }

    public static Object r(Object obj, Class cls, wj1 wj1Var) {
        try {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() == 0) {
                    return null;
                }
                if (wj1Var == null) {
                    wj1Var = wj1.s();
                }
                vf1 vf1VarO = wj1Var.o(cls);
                return vf1VarO instanceof j90 ? ((j90) vf1VarO).a(I(str)) : Enum.valueOf(cls, str);
            }
            if (obj instanceof BigDecimal) {
                int iK0 = k0((BigDecimal) obj);
                Object[] enumConstants = cls.getEnumConstants();
                if (iK0 < enumConstants.length) {
                    return enumConstants[iK0];
                }
            }
            if (obj instanceof Number) {
                int iIntValue = ((Number) obj).intValue();
                Object[] enumConstants2 = cls.getEnumConstants();
                if (iIntValue < enumConstants2.length) {
                    return enumConstants2[iIntValue];
                }
            }
            throw new ou0("can not cast to : " + cls.getName());
        } catch (Exception e2) {
            throw new ou0("can not cast to : " + cls.getName(), e2);
        }
    }

    public static boolean r0(Method method) {
        if (method == null) {
            return false;
        }
        if (F == null && !G) {
            try {
                F = Class.forName("com.fasterxml.jackson.annotation.JsonCreator");
            } catch (Throwable unused) {
                G = true;
            }
        }
        Class<? extends Annotation> cls = F;
        return cls != null && method.isAnnotationPresent(cls);
    }

    public static Float s(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
            }
            throw new ou0("can not cast to float, value : " + obj);
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string) || "NULL".equals(string)) {
            return null;
        }
        if (string.indexOf(44) != -1) {
            string = string.replaceAll(",", "");
        }
        return Float.valueOf(Float.parseFloat(string));
    }

    public static boolean s0(Class cls) {
        if (s == null && !t) {
            try {
                s = xa1.class;
            } catch (Throwable unused) {
                t = true;
            }
        }
        return s != null && cls.isAnnotationPresent(s);
    }

    public static Integer t(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof BigDecimal) {
            return Integer.valueOf(k0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String strReplaceAll = (String) obj;
            if (strReplaceAll.length() == 0 || "null".equals(strReplaceAll) || "NULL".equals(strReplaceAll)) {
                return null;
            }
            if (strReplaceAll.indexOf(44) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(",", "");
            }
            Matcher matcher = a.matcher(strReplaceAll);
            if (matcher.find()) {
                strReplaceAll = matcher.replaceAll("");
            }
            return Integer.valueOf(Integer.parseInt(strReplaceAll));
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it = map.values().iterator();
                it.next();
                return t(it.next());
            }
        }
        throw new ou0("can not cast to int, value : " + obj);
    }

    public static boolean t0(Class cls, String str) {
        if (A == null && !B) {
            try {
                HashMap map = new HashMap();
                hr.a aVar = hr.e;
                map.put(hr.class, new String[]{"getEndInclusive", "isEmpty"});
                jt0.a aVar2 = jt0.e;
                map.put(jt0.class, new String[]{"getEndInclusive", "isEmpty"});
                o41.a aVar3 = o41.e;
                map.put(o41.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(vs.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(us.class, new String[]{"getEndInclusive", "isEmpty"});
                A = map;
            } catch (Throwable unused) {
                B = true;
            }
        }
        if (A == null) {
            return false;
        }
        String[] strArr = (String[]) A.get(cls);
        return strArr != null && Arrays.binarySearch(strArr, str) >= 0;
    }

    public static Object u(Object obj, Class cls) {
        return f(obj, cls, wj1.s());
    }

    public static boolean u0(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i2 != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static Object v(Map map, Class cls, wj1 wj1Var) throws ClassNotFoundException {
        int iIntValueExact = 0;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get(LCObject.KEY_CLASSNAME);
                String str2 = (String) map.get(JSStackTrace.METHOD_NAME_KEY);
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                if (number != null) {
                    iIntValueExact = number instanceof BigDecimal ? ((BigDecimal) number).intValueExact() : number.intValue();
                }
                return new StackTraceElement(str, str2, str3, iIntValueExact);
            }
            Object obj = map.get(ju0.c);
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (wj1Var == null) {
                    wj1Var = wj1.y;
                }
                Class clsH = wj1Var.h(str4, null);
                if (clsH == null) {
                    throw new ClassNotFoundException(str4 + " not found");
                }
                if (!clsH.equals(cls)) {
                    return v(map, clsH, wj1Var);
                }
            }
            if (cls.isInterface()) {
                su0 su0Var = map instanceof su0 ? (su0) map : new su0(map);
                if (wj1Var == null) {
                    wj1Var = wj1.s();
                }
                return wj1Var.l(cls) != null ? ju0.m(ju0.r(su0Var), cls) : Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, su0Var);
            }
            if (cls == Locale.class) {
                Object obj2 = map.get("language");
                Object obj3 = map.get("country");
                if (obj2 instanceof String) {
                    String str5 = (String) obj2;
                    if (obj3 instanceof String) {
                        return new Locale(str5, (String) obj3);
                    }
                    if (obj3 == null) {
                        return new Locale(str5);
                    }
                }
            }
            if (cls == String.class && (map instanceof su0)) {
                return map.toString();
            }
            if (cls == ju0.class && (map instanceof su0)) {
                return map;
            }
            if (cls == LinkedHashMap.class && (map instanceof su0)) {
                Map mapZ = ((su0) map).z();
                if (mapZ instanceof LinkedHashMap) {
                    return mapZ;
                }
            }
            if (cls.isInstance(map)) {
                return map;
            }
            if (cls == su0.class) {
                return new su0(map);
            }
            if (wj1Var == null) {
                wj1Var = wj1.s();
            }
            vf1 vf1VarO = wj1Var.o(cls);
            kv0 kv0Var = vf1VarO instanceof kv0 ? (kv0) vf1VarO : null;
            if (kv0Var != null) {
                return kv0Var.f(map, wj1Var);
            }
            throw new ou0("can not get javaBeanDeserializer. " + cls.getName());
        } catch (Exception e2) {
            throw new ou0(e2.getMessage(), e2);
        }
    }

    public static boolean v0(Class cls) {
        if (D == null && !E) {
            try {
                D = Class.forName("java.nio.file.Path");
            } catch (Throwable unused) {
                E = true;
            }
        }
        Class cls2 = D;
        if (cls2 != null) {
            return cls2.isAssignableFrom(cls);
        }
        return false;
    }

    public static Long w(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Long.valueOf(D0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String strReplaceAll = (String) obj;
            if (strReplaceAll.length() == 0 || "null".equals(strReplaceAll) || "NULL".equals(strReplaceAll)) {
                return null;
            }
            if (strReplaceAll.indexOf(44) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(",", "");
            }
            try {
                return Long.valueOf(Long.parseLong(strReplaceAll));
            } catch (NumberFormatException unused) {
                bv0 bv0Var = new bv0(strReplaceAll);
                Calendar calendarZ = bv0Var.N0(false) ? bv0Var.Z() : null;
                bv0Var.close();
                if (calendarZ != null) {
                    return Long.valueOf(calendarZ.getTimeInMillis());
                }
            }
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it = map.values().iterator();
                it.next();
                return w(it.next());
            }
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        throw new ou0("can not cast to long, value : " + obj);
    }

    public static boolean w0(Class cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            String name = cls2.getName();
            if (name.equals("net.sf.cglib.proxy.Factory") || name.equals("org.springframework.cglib.proxy.Factory") || name.equals("javassist.util.proxy.ProxyObject") || name.equals("org.apache.ibatis.javassist.util.proxy.ProxyObject") || name.equals("org.hibernate.proxy.HibernateProxy") || name.equals("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration")) {
                return true;
            }
        }
        return false;
    }

    public static Short x(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Short.valueOf(M0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str));
        }
        if (obj instanceof Boolean) {
            return Short.valueOf(((Boolean) obj).booleanValue() ? (short) 1 : (short) 0);
        }
        throw new ou0("can not cast to short, value : " + obj);
    }

    public static boolean x0(Method method) {
        if (method == null) {
            return false;
        }
        if (!k) {
            try {
                l = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } catch (Throwable th) {
                k = true;
                throw th;
            }
            k = true;
        }
        Class cls = l;
        return (cls == null || O(method, cls) == null) ? false : true;
    }

    public static java.sql.Date y(Object obj) throws NumberFormatException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.sql.Date) {
            return (java.sql.Date) obj;
        }
        if (obj instanceof Date) {
            return new java.sql.Date(((Date) obj).getTime());
        }
        if (obj instanceof Calendar) {
            return new java.sql.Date(((Calendar) obj).getTimeInMillis());
        }
        long jD0 = obj instanceof BigDecimal ? D0((BigDecimal) obj) : obj instanceof Number ? ((Number) obj).longValue() : 0L;
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if (u0(str)) {
                jD0 = Long.parseLong(str);
            } else {
                bv0 bv0Var = new bv0(str);
                if (!bv0Var.N0(false)) {
                    throw new ou0("can not cast to Timestamp, value : " + str);
                }
                jD0 = bv0Var.Z().getTime().getTime();
            }
        }
        if (jD0 > 0) {
            return new java.sql.Date(jD0);
        }
        throw new ou0("can not cast to Date, value : " + obj);
    }

    public static boolean y0(Class cls) {
        Annotation annotationM;
        Object objInvoke;
        if (K == null && !L) {
            try {
                K = Class.forName("javax.xml.bind.annotation.XmlAccessorType");
            } catch (Throwable unused) {
                L = true;
            }
        }
        if (K == null || (annotationM = M(cls, K)) == null) {
            return false;
        }
        if (M == null && !L) {
            try {
                M = K.getMethod("value", new Class[0]);
            } catch (Throwable unused2) {
                L = true;
            }
        }
        if (M == null) {
            return false;
        }
        if (L) {
            objInvoke = null;
        } else {
            try {
                objInvoke = M.invoke(annotationM, new Object[0]);
            } catch (Throwable unused3) {
                L = true;
            }
        }
        if (objInvoke == null) {
            return false;
        }
        if (J == null && !L) {
            try {
                J = Class.forName("javax.xml.bind.annotation.XmlAccessType");
                N = J.getField("FIELD");
                O = N.get(null);
            } catch (Throwable unused4) {
                L = true;
            }
        }
        return objInvoke == O;
    }

    public static Time z(Object obj) throws NumberFormatException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Time) {
            return (Time) obj;
        }
        if (obj instanceof Date) {
            return new Time(((Date) obj).getTime());
        }
        if (obj instanceof Calendar) {
            return new Time(((Calendar) obj).getTimeInMillis());
        }
        long jD0 = obj instanceof BigDecimal ? D0((BigDecimal) obj) : obj instanceof Number ? ((Number) obj).longValue() : 0L;
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equalsIgnoreCase(str)) {
                return null;
            }
            if (u0(str)) {
                jD0 = Long.parseLong(str);
            } else {
                if (str.length() == 8 && str.charAt(2) == ':' && str.charAt(5) == ':') {
                    return Time.valueOf(str);
                }
                bv0 bv0Var = new bv0(str);
                if (!bv0Var.N0(false)) {
                    throw new ou0("can not cast to Timestamp, value : " + str);
                }
                jD0 = bv0Var.Z().getTime().getTime();
            }
        }
        if (jD0 > 0) {
            return new Time(jD0);
        }
        throw new ou0("can not cast to Date, value : " + obj);
    }

    public static Class z0(String str) {
        return A0(str, null);
    }
}
