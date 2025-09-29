package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.AccessControlException;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;

/* loaded from: classes.dex */
public class wj1 {
    public static boolean A;
    public static boolean B;
    public static boolean C;
    public static final String[] u;
    public static final long[] x;
    public static wj1 y;
    public static boolean z;
    public final eo0 a;
    public final eo0 b;
    public final ConcurrentMap c;
    public boolean d;
    public final ia2 e;
    public rq1 f;
    public ClassLoader g;
    public h h;
    public boolean i;
    public long[] j;
    public long[] k;
    public long[] l;
    public final boolean m;
    public boolean n;
    public boolean o;
    public List p;
    public volatile List q;
    public boolean r;
    public static final String[] s = z(pn0.g("fastjson.parser.deny.internal"));
    public static final String[] t = z(pn0.g("fastjson.parser.deny"));
    public static final boolean v = "true".equals(pn0.g("fastjson.parser.autoTypeSupport"));
    public static final boolean w = "true".equals(pn0.g("fastjson.parser.safeMode"));

    public interface a {
    }

    static {
        String[] strArrZ = z(pn0.g("fastjson.parser.autoTypeAccept"));
        if (strArrZ == null) {
            strArrZ = new String[0];
        }
        u = strArrZ;
        x = new long[]{-9013707057526259810L, -8773806119481270567L, -8421588593326113468L, -8070393259084821111L, -7858127399773263546L, -7043543676283957292L, -6976602508726000783L, -6293031534589903644L, -6081111809668363619L, -5779433778261875721L, -5399450433995651784L, -4540135604787511831L, -4207865850564917696L, -3950343444501679205L, -3714900953609113456L, -3393714734093696063L, -3378497329992063044L, -2631228350337215662L, -2551988546877734201L, -2473987886800209058L, -2265617974881722705L, -1759511109484434299L, -1477946458560579955L, -816725787720647462L, -520183782617964618L, 59775428743665658L, 484499585846206473L, 532945107123976213L, 711449177569584898L, 829148494126372070L, 956883420092542580L, 1233162291719202522L, 1696465274354442213L, 1863557081881630420L, 2238472697200138595L, 2380202963256720577L, 2643099543618286743L, 2793877891138577121L, 3804572268889088203L, 4567982875926242015L, 4784070066737926537L, 4960004821520561233L, 5348524593377618456L, 5454920836284873808L, 5695987590363189151L, 6073645722991901167L, 6114875255374330593L, 6137737446243999215L, 6160752908990493848L, 6939315124833099497L, 7048426940343117278L, 7267793227937552092L, 8331868837379820532L, 8357451534615459155L, 8890227807433646566L, 9166532985682478006L, 9215131087512669423L};
        y = new wj1();
        z = false;
        A = false;
        B = false;
        C = false;
    }

    public wj1() {
        this(false);
    }

    public static Method p(Class cls, Class cls2) throws SecurityException {
        for (Method method : cls.getMethods()) {
            if (Modifier.isStatic(method.getModifiers()) && method.getReturnType() == cls2 && method.getParameterTypes().length == 1 && ((nu0) method.getAnnotation(nu0.class)) != null) {
                return method;
            }
        }
        return null;
    }

    public static Field r(String str, Map map) {
        Field field = (Field) map.get(str);
        if (field == null) {
            field = (Field) map.get("_" + str);
        }
        if (field == null) {
            field = (Field) map.get("m_" + str);
        }
        if (field != null) {
            return field;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            char[] charArray = str.toCharArray();
            charArray[0] = (char) (charArray[0] - ' ');
            field = (Field) map.get(new String(charArray));
        }
        if (str.length() <= 2) {
            return field;
        }
        char cCharAt2 = str.charAt(1);
        if (cCharAt < 'a' || cCharAt > 'z' || cCharAt2 < 'A' || cCharAt2 > 'Z') {
            return field;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                return (Field) entry.getValue();
            }
        }
        return field;
    }

    public static wj1 s() {
        return y;
    }

    public static boolean v(Class cls) {
        return cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == Date.class || cls == java.sql.Date.class || cls == Time.class || cls == Timestamp.class || cls.isEnum();
    }

    public static void w(Class cls, Map map) {
        for (Field field : cls.getDeclaredFields()) {
            String name = field.getName();
            if (!map.containsKey(name)) {
                map.put(name, field);
            }
        }
        if (cls.getSuperclass() == null || cls.getSuperclass() == Object.class) {
            return;
        }
        w(cls.getSuperclass(), map);
    }

    public static String[] z(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(",");
    }

    public void a(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jI = bh2.I(str);
        if (Arrays.binarySearch(this.l, jI) >= 0) {
            return;
        }
        long[] jArr = this.l;
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        jArr2[length] = jI;
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        Arrays.sort(jArr2);
        this.l = jArr2;
    }

    public void b(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jI = bh2.I(str);
        if (Arrays.binarySearch(this.k, jI) >= 0) {
            return;
        }
        long[] jArr = this.k;
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        jArr2[length] = jI;
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        Arrays.sort(jArr2);
        this.k = jArr2;
    }

    public void c(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        long jI = bh2.I(str);
        long[] jArr = this.j;
        if (jArr == null) {
            this.j = new long[]{jI};
            return;
        }
        if (Arrays.binarySearch(jArr, jI) >= 0) {
            return;
        }
        long[] jArr2 = this.j;
        int length = jArr2.length;
        long[] jArr3 = new long[length + 1];
        jArr3[length] = jI;
        System.arraycopy(jArr2, 0, jArr3, 0, jArr2.length);
        Arrays.sort(jArr3);
        this.j = jArr3;
    }

    public final void d(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            a(str);
        }
    }

    public final void e(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            b(str);
        }
    }

    public final void f(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            c(str);
        }
    }

    public Class g(Class cls) {
        return l(cls) != null ? cls : i(cls.getName(), null, ju0.f);
    }

    public Class h(String str, Class cls) {
        return i(str, cls, ju0.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Class i(java.lang.String r24, java.lang.Class r25, int r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1015
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj1.i(java.lang.String, java.lang.Class, int):java.lang.Class");
    }

    public oc0 j(wj1 wj1Var, lv0 lv0Var, pc0 pc0Var) {
        Class clsDeserializeUsing;
        Class cls = lv0Var.a;
        Class cls2 = pc0Var.e;
        pu0 pu0VarD = pc0Var.d();
        Class cls3 = null;
        if (pu0VarD != null && (clsDeserializeUsing = pu0VarD.deserializeUsing()) != Void.class) {
            cls3 = clsDeserializeUsing;
        }
        return (cls3 == null && (cls2 == List.class || cls2 == ArrayList.class)) ? new p8(wj1Var, cls, pc0Var) : new n00(wj1Var, cls, pc0Var);
    }

    public vf1 k(Class cls, Type type) {
        pu0 pu0VarD;
        Method method;
        h hVar;
        boolean zA = this.d & (!this.m);
        if (zA) {
            hv0 hv0Var = (hv0) bh2.M(cls, hv0.class);
            if (hv0Var != null) {
                Class clsDeserializer = hv0Var.deserializer();
                if (clsDeserializer != Void.class) {
                    try {
                        Object objNewInstance = clsDeserializer.newInstance();
                        if (objNewInstance instanceof vf1) {
                            return (vf1) objNewInstance;
                        }
                    } catch (Throwable unused) {
                    }
                }
                zA = hv0Var.asm() && hv0Var.parseFeatures().length == 0;
            }
            if (zA) {
                Class clsF = lv0.f(cls, hv0Var);
                if (clsF == null) {
                    clsF = cls;
                }
                while (true) {
                    if (!Modifier.isPublic(clsF.getModifiers())) {
                        zA = false;
                        break;
                    }
                    clsF = clsF.getSuperclass();
                    if (clsF == Object.class || clsF == null) {
                        break;
                    }
                }
            }
        }
        if (cls.getTypeParameters().length != 0) {
            zA = false;
        }
        if (zA && (hVar = this.h) != null && hVar.a.c(cls)) {
            zA = false;
        }
        if (zA) {
            zA = j.a(cls.getSimpleName());
        }
        if (zA) {
            if (cls.isInterface()) {
                zA = false;
            }
            lv0 lv0VarC = lv0.c(cls, type, this.f, false, bh2.b, this.n);
            if (zA && lv0VarC.h.length > 200) {
                zA = false;
            }
            Constructor constructor = lv0VarC.c;
            if (zA && constructor == null && !cls.isInterface()) {
                zA = false;
            }
            for (pc0 pc0Var : lv0VarC.h) {
                if (!pc0Var.i) {
                    Class cls2 = pc0Var.e;
                    if (Modifier.isPublic(cls2.getModifiers()) && ((!cls2.isMemberClass() || Modifier.isStatic(cls2.getModifiers())) && ((pc0Var.l() == null || j.a(pc0Var.l().getName())) && (((pu0VarD = pc0Var.d()) == null || (j.a(pu0VarD.name()) && pu0VarD.format().length() == 0 && pu0VarD.deserializeUsing() == Void.class && pu0VarD.parseFeatures().length == 0 && !pu0VarD.unwrapped())) && (((method = pc0Var.b) == null || method.getParameterTypes().length <= 1) && (!cls2.isEnum() || (o(cls2) instanceof j90))))))) {
                    }
                }
                zA = false;
                break;
            }
        }
        boolean z2 = (zA && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) ? false : zA;
        if ((z2 && bh2.y0(cls)) || !z2) {
            return new kv0(this, cls, type);
        }
        lv0 lv0VarB = lv0.b(cls, type, this.f);
        try {
            return this.h.v(this, lv0VarB);
        } catch (NoSuchMethodException unused2) {
            return new kv0(this, cls, type);
        } catch (ou0 unused3) {
            return new kv0(this, lv0VarB);
        } catch (Exception e) {
            throw new ou0("create asm deserializer error, " + cls.getName(), e);
        }
    }

    public vf1 l(Type type) {
        Type typeH = ju0.h(type);
        if (typeH == null) {
            return (vf1) this.a.b(type);
        }
        eo0 eo0Var = (eo0) this.b.b(type);
        if (eo0Var == null) {
            return null;
        }
        return (vf1) eo0Var.b(typeH);
    }

    public ClassLoader m() {
        return this.g;
    }

    public vf1 n(Class cls, Type type) {
        vf1 vf1VarK;
        vf1 uq1Var;
        Method methodP;
        Iterator it;
        Class clsMappingTo;
        Type type2 = type;
        vf1 vf1VarL = l(type2);
        if (vf1VarL == null && (type2 instanceof qj1)) {
            vf1VarL = l(ah2.b((qj1) type2));
        }
        if (vf1VarL != null) {
            return vf1VarL;
        }
        if (type2 == null) {
            type2 = cls;
        }
        vf1 vf1VarL2 = l(type2);
        if (vf1VarL2 != null) {
            return vf1VarL2;
        }
        hv0 hv0Var = (hv0) bh2.M(cls, hv0.class);
        if (hv0Var != null && (clsMappingTo = hv0Var.mappingTo()) != Void.class) {
            return n(clsMappingTo, clsMappingTo);
        }
        if ((type2 instanceof WildcardType) || (type2 instanceof TypeVariable) || (type2 instanceof ParameterizedType)) {
            vf1VarL2 = l(cls);
        }
        if (vf1VarL2 != null) {
            return vf1VarL2;
        }
        Iterator it2 = this.p.iterator();
        if (it2.hasNext()) {
            df2.a(it2.next());
            throw null;
        }
        String strReplace = cls.getName().replace('$', '.');
        if (strReplace.startsWith("java.awt.") && pb.j(cls) && !z) {
            String[] strArr = {"java.awt.Point", "java.awt.Font", "java.awt.Rectangle", "java.awt.Color"};
            for (int i = 0; i < 4; i++) {
                try {
                    String str = strArr[i];
                    if (str.equals(strReplace)) {
                        Class<?> cls2 = Class.forName(str);
                        pb pbVar = pb.a;
                        x(cls2, pbVar);
                        return pbVar;
                    }
                } catch (Throwable unused) {
                    z = true;
                }
            }
            vf1VarL2 = pb.a;
        }
        if (!A) {
            try {
                if (strReplace.startsWith("java.time.")) {
                    String[] strArr2 = {"java.time.LocalDateTime", "java.time.LocalDate", "java.time.LocalTime", "java.time.ZonedDateTime", "java.time.OffsetDateTime", "java.time.OffsetTime", "java.time.ZoneOffset", "java.time.ZoneRegion", "java.time.ZoneId", "java.time.Period", "java.time.Duration", "java.time.Instant"};
                    int i2 = 0;
                    for (int i3 = 12; i2 < i3; i3 = 12) {
                        String str2 = strArr2[i2];
                        if (str2.equals(strReplace)) {
                            Class<?> cls3 = Class.forName(str2);
                            ay0 ay0Var = ay0.a;
                            x(cls3, ay0Var);
                            return ay0Var;
                        }
                        i2++;
                    }
                } else if (strReplace.startsWith("java.util.Optional")) {
                    String[] strArr3 = {"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"};
                    for (int i4 = 0; i4 < 4; i4++) {
                        String str3 = strArr3[i4];
                        if (str3.equals(strReplace)) {
                            Class<?> cls4 = Class.forName(str3);
                            ii1 ii1Var = ii1.a;
                            x(cls4, ii1Var);
                            return ii1Var;
                        }
                    }
                }
            } catch (Throwable unused2) {
                A = true;
            }
        }
        if (!B) {
            try {
                if (strReplace.startsWith("org.joda.time.")) {
                    String[] strArr4 = {"org.joda.time.DateTime", "org.joda.time.LocalDate", "org.joda.time.LocalDateTime", "org.joda.time.LocalTime", "org.joda.time.Instant", "org.joda.time.Period", "org.joda.time.Duration", "org.joda.time.DateTimeZone", "org.joda.time.format.DateTimeFormatter"};
                    for (int i5 = 0; i5 < 9; i5++) {
                        String str4 = strArr4[i5];
                        if (str4.equals(strReplace)) {
                            Class<?> cls5 = Class.forName(str4);
                            vf1VarL2 = ry0.a;
                            x(cls5, vf1VarL2);
                            return vf1VarL2;
                        }
                    }
                }
            } catch (Throwable unused3) {
                B = true;
            }
        }
        if (!C && strReplace.startsWith("com.google.common.collect.")) {
            try {
                String[] strArr5 = {"com.google.common.collect.HashMultimap", "com.google.common.collect.LinkedListMultimap", "com.google.common.collect.LinkedHashMultimap", "com.google.common.collect.ArrayListMultimap", "com.google.common.collect.TreeMultimap"};
                for (int i6 = 0; i6 < 5; i6++) {
                    String str5 = strArr5[i6];
                    if (str5.equals(strReplace)) {
                        Class<?> cls6 = Class.forName(str5);
                        vf1VarL2 = tk0.a;
                        x(cls6, vf1VarL2);
                        return vf1VarL2;
                    }
                }
            } catch (ClassNotFoundException unused4) {
                C = true;
            }
        }
        if (strReplace.equals("java.nio.ByteBuffer")) {
            vf1VarL2 = ug.a;
            x(cls, vf1VarL2);
        }
        if (strReplace.equals("java.nio.file.Path")) {
            vf1VarL2 = mb1.b;
            x(cls, vf1VarL2);
        }
        if (cls == Map.Entry.class) {
            vf1VarL2 = mb1.b;
            x(cls, vf1VarL2);
        }
        if (strReplace.equals("org.javamoney.moneta.Money")) {
            vf1VarL2 = xb1.a;
            x(cls, vf1VarL2);
        }
        try {
            it = g22.a(nb.class, Thread.currentThread().getContextClassLoader()).iterator();
        } catch (Exception unused5) {
        }
        if (it.hasNext()) {
            df2.a(it.next());
            throw null;
        }
        if (vf1VarL2 == null) {
            vf1VarL2 = l(type2);
        }
        if (vf1VarL2 != null) {
            return vf1VarL2;
        }
        if (cls.isEnum()) {
            if (this.n) {
                for (Method method : cls.getMethods()) {
                    if (bh2.r0(method)) {
                        vf1 vf1VarK2 = k(cls, type2);
                        x(type2, vf1VarK2);
                        return vf1VarK2;
                    }
                }
            }
            Class cls7 = (Class) ju0.h(cls);
            hv0 hv0Var2 = (hv0) bh2.M(cls7 != null ? cls7 : cls, hv0.class);
            if (hv0Var2 != null) {
                try {
                    vf1 vf1Var = (vf1) hv0Var2.deserializer().newInstance();
                    x(cls, vf1Var);
                    return vf1Var;
                } catch (Throwable unused6) {
                }
            }
            if (cls7 != null) {
                Method methodP2 = p(cls7, cls);
                if (methodP2 != null) {
                    try {
                        methodP = cls.getMethod(methodP2.getName(), methodP2.getParameterTypes());
                    } catch (Exception unused7) {
                    }
                } else {
                    methodP = null;
                }
            } else {
                methodP = p(cls, cls);
            }
            if (methodP != null) {
                i90 i90Var = new i90(methodP);
                x(cls, i90Var);
                return i90Var;
            }
            vf1VarK = q(cls);
        } else if (cls.isArray()) {
            vf1VarK = uf1.a;
        } else if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class || Collection.class.isAssignableFrom(cls)) {
            vf1VarK = jt.a;
        } else if (Map.class.isAssignableFrom(cls)) {
            vf1VarK = f81.a;
        } else {
            if (Throwable.class.isAssignableFrom(cls)) {
                uq1Var = new be2(this, cls);
            } else if (tq1.class.isAssignableFrom(cls)) {
                uq1Var = new uq1(cls);
            } else {
                vf1VarK = cls == InetAddress.class ? mb1.b : k(cls, type2);
            }
            vf1VarK = uq1Var;
        }
        x(type2, vf1VarK);
        return vf1VarK;
    }

    public vf1 o(Type type) {
        vf1 vf1VarL = l(type);
        if (vf1VarL != null) {
            return vf1VarL;
        }
        if (type instanceof Class) {
            return n((Class) type, type);
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            return rawType instanceof Class ? n((Class) rawType, type) : o(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return o(upperBounds[0]);
            }
        }
        return pv0.a;
    }

    public vf1 q(Class cls) {
        return new j90(cls);
    }

    public final void t() {
        eo0 eo0Var = this.a;
        mb1 mb1Var = mb1.b;
        eo0Var.c(SimpleDateFormat.class, mb1Var);
        this.a.c(Timestamp.class, g62.c);
        this.a.c(java.sql.Date.class, g62.b);
        this.a.c(Time.class, ie2.a);
        this.a.c(Date.class, oz.a);
        eo0 eo0Var2 = this.a;
        jh jhVar = jh.b;
        eo0Var2.c(Calendar.class, jhVar);
        this.a.c(XMLGregorianCalendar.class, jhVar);
        this.a.c(su0.class, f81.a);
        eo0 eo0Var3 = this.a;
        jt jtVar = jt.a;
        eo0Var3.c(ku0.class, jtVar);
        this.a.c(Map.class, f81.a);
        this.a.c(HashMap.class, f81.a);
        this.a.c(LinkedHashMap.class, f81.a);
        this.a.c(TreeMap.class, f81.a);
        this.a.c(ConcurrentMap.class, f81.a);
        this.a.c(ConcurrentHashMap.class, f81.a);
        this.a.c(Collection.class, jtVar);
        this.a.c(List.class, jtVar);
        this.a.c(ArrayList.class, jtVar);
        eo0 eo0Var4 = this.a;
        pv0 pv0Var = pv0.a;
        eo0Var4.c(Object.class, pv0Var);
        this.a.c(String.class, l72.a);
        this.a.c(StringBuffer.class, l72.a);
        this.a.c(StringBuilder.class, l72.a);
        eo0 eo0Var5 = this.a;
        Class cls = Character.TYPE;
        ir irVar = ir.a;
        eo0Var5.c(cls, irVar);
        this.a.c(Character.class, irVar);
        eo0 eo0Var6 = this.a;
        Class cls2 = Byte.TYPE;
        sf1 sf1Var = sf1.a;
        eo0Var6.c(cls2, sf1Var);
        this.a.c(Byte.class, sf1Var);
        this.a.c(Short.TYPE, sf1Var);
        this.a.c(Short.class, sf1Var);
        this.a.c(Integer.TYPE, mt0.a);
        this.a.c(Integer.class, mt0.a);
        this.a.c(Long.TYPE, k41.a);
        this.a.c(Long.class, k41.a);
        this.a.c(BigInteger.class, md.c);
        this.a.c(BigDecimal.class, ld.c);
        this.a.c(Float.TYPE, te0.b);
        this.a.c(Float.class, te0.b);
        this.a.c(Double.TYPE, sf1Var);
        this.a.c(Double.class, sf1Var);
        eo0 eo0Var7 = this.a;
        Class cls3 = Boolean.TYPE;
        Cif cif = Cif.a;
        eo0Var7.c(cls3, cif);
        this.a.c(Boolean.class, cif);
        this.a.c(Class.class, mb1Var);
        this.a.c(char[].class, new dr());
        this.a.c(AtomicBoolean.class, cif);
        this.a.c(AtomicInteger.class, mt0.a);
        this.a.c(AtomicLong.class, k41.a);
        eo0 eo0Var8 = this.a;
        uv1 uv1Var = uv1.a;
        eo0Var8.c(AtomicReference.class, uv1Var);
        this.a.c(WeakReference.class, uv1Var);
        this.a.c(SoftReference.class, uv1Var);
        this.a.c(UUID.class, mb1Var);
        this.a.c(TimeZone.class, mb1Var);
        this.a.c(Locale.class, mb1Var);
        this.a.c(Currency.class, mb1Var);
        this.a.c(Inet4Address.class, mb1Var);
        this.a.c(Inet6Address.class, mb1Var);
        this.a.c(InetSocketAddress.class, mb1Var);
        this.a.c(File.class, mb1Var);
        this.a.c(URI.class, mb1Var);
        this.a.c(URL.class, mb1Var);
        this.a.c(Pattern.class, mb1Var);
        this.a.c(Charset.class, mb1Var);
        this.a.c(xu0.class, mb1Var);
        this.a.c(Number.class, sf1Var);
        eo0 eo0Var9 = this.a;
        x9 x9Var = x9.a;
        eo0Var9.c(AtomicIntegerArray.class, x9Var);
        this.a.c(AtomicLongArray.class, x9Var);
        this.a.c(StackTraceElement.class, j62.a);
        this.a.c(Serializable.class, pv0Var);
        this.a.c(Cloneable.class, pv0Var);
        this.a.c(Comparable.class, pv0Var);
        this.a.c(Closeable.class, pv0Var);
        this.a.c(wu0.class, new uu0());
    }

    public boolean u() {
        return this.n;
    }

    public void x(Type type, vf1 vf1Var) {
        Type typeH = ju0.h(type);
        if (typeH == null) {
            this.a.c(type, vf1Var);
            return;
        }
        eo0 eo0Var = (eo0) this.b.b(type);
        if (eo0Var == null) {
            eo0Var = new eo0(4);
            this.b.c(type, eo0Var);
        }
        eo0Var.c(typeH, vf1Var);
    }

    public void y(boolean z2) {
        this.d = z2;
    }

    public wj1(boolean z2) {
        this(null, null, z2);
    }

    public wj1(h hVar, ClassLoader classLoader, boolean z2) {
        this.a = new eo0();
        this.b = new eo0(16);
        this.c = new ConcurrentHashMap(16, 0.75f, 1);
        this.d = !j.b;
        this.e = new ia2(4096);
        this.i = v;
        this.n = false;
        this.o = bh2.b;
        this.p = new ArrayList();
        this.r = w;
        this.k = new long[]{-9164606388214699518L, -8720046426850100497L, -8649961213709896794L, -8165637398350707645L, -8109300701639721088L, -7966123100503199569L, -7921218830998286408L, -7775351613326101303L, -7768608037458185275L, -7766605818834748097L, -6835437086156813536L, -6316154655839304624L, -6179589609550493385L, -6149093380703242441L, -6025144546313590215L, -5939269048541779808L, -5885964883385605994L, -5764804792063216819L, -5472097725414717105L, -5194641081268104286L, -5076846148177416215L, -4837536971810737970L, -4703320437989596122L, -4608341446948126581L, -4537258998789938600L, -4438775680185074100L, -4314457471973557243L, -4150995715611818742L, -4082057040235125754L, -3975378478825053783L, -3935185854875733362L, -3319207949486691020L, -3077205613010077203L, -3053747177772160511L, -2995060141064716555L, -2825378362173150292L, -2533039401923731906L, -2439930098895578154L, -2378990704010641148L, -2364987994247679115L, -2262244760619952081L, -2192804397019347313L, -2095516571388852610L, -1872417015366588117L, -1650485814983027158L, -1589194880214235129L, -965955008570215305L, -905177026366752536L, -831789045734283466L, -582813228520337988L, -254670111376247151L, -219577392946377768L, -190281065685395680L, -26639035867733124L, -9822483067882491L, 4750336058574309L, 33238344207745342L, 156405680656087946L, 218512992947536312L, 313864100207897507L, 386461436234701831L, 823641066473609950L, 1073634739308289776L, 1153291637701043748L, 1203232727967308606L, 1214780596910349029L, 1459860845934817624L, 1502845958873959152L, 1534439610567445754L, 1698504441317515818L, 1818089308493370394L, 2078113382421334967L, 2164696723069287854L, 2622551729063269307L, 2653453629929770569L, 2660670623866180977L, 2731823439467737506L, 2836431254737891113L, 2930861374593775110L, 3085473968517218653L, 3089451460101527857L, 3114862868117605599L, 3129395579983849527L, 3256258368248066264L, 3452379460455804429L, 3547627781654598988L, 3637939656440441093L, 3688179072722109200L, 3718352661124136681L, 3730752432285826863L, 3794316665763266033L, 4000049462512838776L, 4046190361520671643L, 4147696707147271408L, 4193204392725694463L, 4241163808635564644L, 4254584350247334433L, 4814658433570175913L, 4841947709850912914L, 4904007817188630457L, 5100336081510080343L, 5274044858141538265L, 5347909877633654828L, 5450448828334921485L, 5474268165959054640L, 5545425291794704408L, 5596129856135573697L, 5688200883751798389L, 5751393439502795295L, 5944107969236155580L, 6007332606592876737L, 6280357960959217660L, 6456855723474196908L, 6511035576063254270L, 6534946468240507089L, 6584624952928234050L, 6734240326434096246L, 6742705432718011780L, 6854854816081053523L, 7045245923763966215L, 7123326897294507060L, 7179336928365889465L, 7240293012336844478L, 7347653049056829645L, 7375862386996623731L, 7442624256860549330L, 7617522210483516279L, 7658177784286215602L, 8055461369741094911L, 8389032537095247355L, 8409640769019589119L, 8488266005336625107L, 8537233257283452655L, 8838294710098435315L, 9140390920032557669L, 9140416208800006522L};
        long[] jArr = new long[u.length];
        int i = 0;
        while (true) {
            String[] strArr = u;
            if (i >= strArr.length) {
                break;
            }
            jArr[i] = bh2.I(strArr[i]);
            i++;
        }
        Arrays.sort(jArr);
        this.l = jArr;
        this.m = z2;
        if (hVar == null && !j.b) {
            try {
                if (classLoader == null) {
                    hVar = new h(new g());
                } else {
                    hVar = new h(classLoader);
                }
            } catch (ExceptionInInitializerError | NoClassDefFoundError | AccessControlException unused) {
            }
        }
        this.h = hVar;
        if (hVar == null) {
            this.d = false;
        }
        t();
        e(t);
        f(s);
        d(u);
    }
}
