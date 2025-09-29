package defpackage;

import defpackage.r00;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class f81 extends zw {
    public static f81 a = new f81();

    public static Object i(r00 r00Var, Map map, Type type, Type type2, Object obj) {
        Object objB;
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() != 12 && qu0Var.A() != 16) {
            throw new ou0("syntax error, expect {, actual " + qu0Var.O());
        }
        vf1 vf1VarO = r00Var.h().o(type);
        vf1 vf1VarO2 = r00Var.h().o(type2);
        qu0Var.o(vf1VarO.c());
        tj1 tj1VarI = r00Var.i();
        while (qu0Var.A() != 13) {
            try {
                Object obj2 = null;
                if (qu0Var.A() == 4 && qu0Var.Q() && !qu0Var.B(cc0.DisableSpecialKeyDetect)) {
                    qu0Var.s(4);
                    if (qu0Var.A() != 4) {
                        throw new ou0("illegal ref, " + gv0.a(qu0Var.A()));
                    }
                    String strT = qu0Var.t();
                    if ("..".equals(strT)) {
                        obj2 = tj1VarI.b.a;
                    } else if ("$".equals(strT)) {
                        tj1 tj1Var = tj1VarI;
                        while (true) {
                            tj1 tj1Var2 = tj1Var.b;
                            if (tj1Var2 == null) {
                                break;
                            }
                            tj1Var = tj1Var2;
                        }
                        obj2 = tj1Var.a;
                    } else {
                        r00Var.e(new r00.a(tj1VarI, strT));
                        r00Var.T(1);
                    }
                    qu0Var.o(13);
                    if (qu0Var.A() != 13) {
                        throw new ou0("illegal ref");
                    }
                    qu0Var.o(16);
                    return obj2;
                }
                if (map.size() == 0 && qu0Var.A() == 4 && ju0.c.equals(qu0Var.t()) && !qu0Var.B(cc0.DisableSpecialKeyDetect)) {
                    qu0Var.s(4);
                    qu0Var.o(16);
                    if (qu0Var.A() == 13) {
                        qu0Var.i();
                        return map;
                    }
                    qu0Var.o(vf1VarO.c());
                }
                if (qu0Var.A() == 4 && (vf1VarO instanceof kv0)) {
                    String strT2 = qu0Var.t();
                    qu0Var.i();
                    r00 r00Var2 = new r00(strT2, r00Var.h(), r00Var.o().D());
                    r00Var2.R(r00Var.k());
                    objB = vf1VarO.b(r00Var2, type, null);
                } else {
                    objB = vf1VarO.b(r00Var, type, null);
                }
                if (qu0Var.A() != 17) {
                    throw new ou0("syntax error, expect :, actual " + qu0Var.A());
                }
                qu0Var.o(vf1VarO2.c());
                Object objB2 = vf1VarO2.b(r00Var, type2, objB);
                r00Var.g(map, objB);
                map.put(objB, objB2);
                if (qu0Var.A() == 16) {
                    qu0Var.o(vf1VarO.c());
                }
            } finally {
                r00Var.Q(tj1VarI);
            }
        }
        qu0Var.o(16);
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0227, code lost:
    
        return r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e5 A[Catch: all -> 0x00c3, TRY_ENTER, TryCatch #0 {all -> 0x00c3, blocks: (B:25:0x00a5, B:29:0x00b8, B:35:0x00d0, B:60:0x0165, B:62:0x0177, B:64:0x017f, B:66:0x0185, B:73:0x01af, B:75:0x01b7, B:77:0x01c0, B:80:0x01c7, B:82:0x01d4, B:84:0x01d8, B:85:0x01db, B:69:0x019c, B:72:0x01a7, B:88:0x01e5, B:90:0x01ea, B:91:0x01ed, B:93:0x01f5, B:95:0x01fe, B:101:0x0219, B:94:0x01fa, B:38:0x00e3, B:39:0x00fb, B:42:0x0100, B:47:0x0113, B:49:0x011b, B:52:0x012d, B:53:0x0145, B:54:0x0146, B:55:0x014b, B:56:0x014c, B:58:0x0154, B:107:0x0228, B:108:0x0248, B:109:0x0249, B:110:0x024e), top: B:113:0x00a5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map j(defpackage.r00 r11, java.util.Map r12, java.lang.reflect.Type r13, java.lang.Object r14, int r15) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f81.j(r00, java.util.Map, java.lang.reflect.Type, java.lang.Object, int):java.util.Map");
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }

    @Override // defpackage.zw
    public Object e(r00 r00Var, Type type, Object obj, String str, int i) {
        if (type == su0.class) {
            r00Var.m();
            return r00Var.E();
        }
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 8) {
            qu0Var.o(16);
            return null;
        }
        boolean z = (type instanceof Class) && "java.util.Collections$UnmodifiableMap".equals(((Class) type).getName());
        Map mapG = (qu0Var.D() & cc0.OrderedField.a) != 0 ? g(type, qu0Var.D()) : f(type);
        tj1 tj1VarI = r00Var.i();
        try {
            r00Var.O(tj1VarI, mapG, obj);
            Object objH = h(r00Var, type, obj, mapG, i);
            if (z) {
                objH = Collections.unmodifiableMap((Map) objH);
            }
            return objH;
        } finally {
            r00Var.Q(tj1VarI);
        }
    }

    public Map f(Type type) {
        return g(type, ju0.g);
    }

    public Map g(Type type, int i) {
        if (type == Properties.class) {
            return new Properties();
        }
        if (type == Hashtable.class) {
            return new Hashtable();
        }
        if (type == IdentityHashMap.class) {
            return new IdentityHashMap();
        }
        if (type == SortedMap.class || type == TreeMap.class) {
            return new TreeMap();
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return new ConcurrentHashMap();
        }
        if (type == Map.class) {
            return (cc0.OrderedField.a & i) != 0 ? new LinkedHashMap() : new HashMap();
        }
        if (type == HashMap.class) {
            return new HashMap();
        }
        if (type == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            return EnumMap.class.equals(rawType) ? new EnumMap((Class) parameterizedType.getActualTypeArguments()[0]) : g(rawType, i);
        }
        Class cls = (Class) type;
        if (cls.isInterface()) {
            throw new ou0("unsupport type " + type);
        }
        if ("java.util.Collections$UnmodifiableMap".equals(cls.getName())) {
            return new HashMap();
        }
        try {
            return (Map) cls.newInstance();
        } catch (Exception e) {
            throw new ou0("unsupport type " + type, e);
        }
    }

    public Object h(r00 r00Var, Type type, Object obj, Map map, int i) {
        if (!(type instanceof ParameterizedType)) {
            return r00Var.K(map, obj);
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type type2 = parameterizedType.getActualTypeArguments()[0];
        Type type3 = map.getClass().getName().equals("org.springframework.util.LinkedMultiValueMap") ? List.class : parameterizedType.getActualTypeArguments()[1];
        return String.class == type2 ? j(r00Var, map, type3, obj, i) : i(r00Var, map, type2, type3, obj);
    }
}
