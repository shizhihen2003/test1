package defpackage;

import com.facebook.hermes.intl.Constants;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class ju0 implements fv0, lu0 {
    public static final ThreadLocal j;
    public static final ThreadLocal m;
    public static TimeZone a = TimeZone.getDefault();
    public static Locale b = Locale.getDefault();
    public static String c = "@type";
    public static final a22[] d = new a22[0];
    public static String e = "yyyy-MM-dd HH:mm:ss";
    public static final ConcurrentHashMap i = new ConcurrentHashMap(16);
    public static int f = ((((((cc0.AutoCloseSource.a() | cc0.InternFieldNames.a()) | cc0.UseBigDecimal.a()) | cc0.AllowUnQuotedFieldNames.a()) | cc0.AllowSingleQuotes.a()) | cc0.AllowArbitraryCommas.a()) | cc0.SortFeidFastMatch.a()) | cc0.IgnoreNotMatch.a();
    public static int g = ((d22.QuoteFieldNames.a() | d22.SkipTransientField.a()) | d22.WriteEnumUsingName.a()) | d22.SortField.a();

    static {
        g(pn0.a);
        j = new ThreadLocal();
        m = new ThreadLocal();
    }

    public static void g(Properties properties) {
        String property = properties.getProperty("fastjson.serializerFeatures.MapSortField");
        int iA = d22.MapSortField.a();
        if ("true".equals(property)) {
            g |= iA;
        } else if (Constants.CASEFIRST_FALSE.equals(property)) {
            g &= ~iA;
        }
        if ("true".equals(properties.getProperty("parser.features.NonStringKeyAsString"))) {
            f |= cc0.NonStringKeyAsString.a();
        }
        if ("true".equals(properties.getProperty("parser.features.ErrorOnEnumNotMatch")) || "true".equals(properties.getProperty("fastjson.parser.features.ErrorOnEnumNotMatch"))) {
            f |= cc0.ErrorOnEnumNotMatch.a();
        }
        if (Constants.CASEFIRST_FALSE.equals(properties.getProperty("fastjson.asmEnable"))) {
            wj1.y.y(false);
            z12.j.l(false);
        }
    }

    public static Type h(Type type) {
        if (type != null) {
            return (Type) i.get(type);
        }
        return null;
    }

    public static Object i(String str) {
        return j(str, f);
    }

    public static Object j(String str, int i2) {
        return k(str, wj1.s(), i2);
    }

    public static Object k(String str, wj1 wj1Var, int i2) {
        if (str == null) {
            return null;
        }
        r00 r00Var = new r00(str, wj1Var, i2);
        Object objU = r00Var.u();
        r00Var.s(objU);
        r00Var.close();
        return objU;
    }

    public static su0 l(String str) {
        Object objI = i(str);
        if (objI instanceof su0) {
            return (su0) objI;
        }
        try {
            return (su0) p(objI);
        } catch (RuntimeException e2) {
            throw new ou0("can not cast to JSONObject.", e2);
        }
    }

    public static Object m(String str, Class cls) {
        return n(str, cls, new cc0[0]);
    }

    public static Object n(String str, Class cls, cc0... cc0VarArr) {
        return o(str, cls, wj1.y, null, f, cc0VarArr);
    }

    public static Object o(String str, Type type, wj1 wj1Var, uj1 uj1Var, int i2, cc0... cc0VarArr) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (cc0VarArr != null) {
            for (cc0 cc0Var : cc0VarArr) {
                i2 |= cc0Var.a;
            }
        }
        r00 r00Var = new r00(str, wj1Var, i2);
        Object objI = r00Var.I(type, null);
        r00Var.s(objI);
        r00Var.close();
        return objI;
    }

    public static Object p(Object obj) {
        return q(obj, z12.j);
    }

    public static Object q(Object obj, z12 z12Var) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof ju0) {
            return obj;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            int size = map.size();
            su0 su0Var = new su0(map instanceof LinkedHashMap ? new LinkedHashMap(size) : map instanceof TreeMap ? new TreeMap() : new HashMap(size));
            for (Map.Entry entry : map.entrySet()) {
                su0Var.put(bh2.A(entry.getKey()), q(entry.getValue(), z12Var));
            }
            return su0Var;
        }
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            ku0 ku0Var = new ku0(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ku0Var.add(q(it.next(), z12Var));
            }
            return ku0Var;
        }
        if (obj instanceof cv0) {
            return i(r(obj));
        }
        Class<?> cls = obj.getClass();
        if (cls.isEnum()) {
            return ((Enum) obj).name();
        }
        boolean z = false;
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            ku0 ku0Var2 = new ku0(length);
            for (int i2 = 0; i2 < length; i2++) {
                ku0Var2.add(p(Array.get(obj, i2)));
            }
            return ku0Var2;
        }
        if (wj1.v(cls)) {
            return obj;
        }
        zf1 zf1VarH = z12Var.h(cls);
        if (!(zf1VarH instanceof mv0)) {
            return i(u(obj, z12Var, new d22[0]));
        }
        mv0 mv0Var = (mv0) zf1VarH;
        hv0 hv0VarO = mv0Var.o();
        if (hv0VarO != null) {
            boolean z2 = false;
            for (d22 d22Var : hv0VarO.serialzeFeatures()) {
                if (d22Var == d22.SortField || d22Var == d22.MapSortField) {
                    z2 = true;
                }
            }
            z = z2;
        }
        su0 su0Var2 = new su0(z);
        try {
            for (Map.Entry entry2 : mv0Var.n(obj).entrySet()) {
                su0Var2.put((String) entry2.getKey(), q(entry2.getValue(), z12Var));
            }
            return su0Var2;
        } catch (Exception e2) {
            throw new ou0("toJSON error", e2);
        }
    }

    public static String r(Object obj) {
        return v(obj, d, new d22[0]);
    }

    public static String s(Object obj, z12 z12Var, a22 a22Var, d22... d22VarArr) {
        return t(obj, z12Var, new a22[]{a22Var}, null, g, d22VarArr);
    }

    public static String t(Object obj, z12 z12Var, a22[] a22VarArr, String str, int i2, d22... d22VarArr) {
        c22 c22Var = new c22(null, i2, d22VarArr);
        try {
            ev0 ev0Var = new ev0(c22Var, z12Var);
            if (str != null && str.length() != 0) {
                ev0Var.w(str);
                ev0Var.h(d22.WriteDateUseDateFormat, true);
            }
            if (a22VarArr != null) {
                for (a22 a22Var : a22VarArr) {
                    ev0Var.b(null);
                }
            }
            ev0Var.x(obj);
            String string = c22Var.toString();
            c22Var.close();
            return string;
        } catch (Throwable th) {
            c22Var.close();
            throw th;
        }
    }

    public static String u(Object obj, z12 z12Var, d22... d22VarArr) {
        return s(obj, z12Var, null, d22VarArr);
    }

    public static String v(Object obj, a22[] a22VarArr, d22... d22VarArr) {
        return t(obj, z12.j, a22VarArr, null, g, d22VarArr);
    }

    @Override // defpackage.fv0
    public void d(Appendable appendable) {
        c22 c22Var = new c22();
        try {
            try {
                new ev0(c22Var).x(this);
                appendable.append(c22Var.toString());
            } catch (IOException e2) {
                throw new ou0(e2.getMessage(), e2);
            }
        } finally {
            c22Var.close();
        }
    }

    @Override // defpackage.lu0
    public String e() {
        c22 c22Var = new c22();
        try {
            new ev0(c22Var).x(this);
            return c22Var.toString();
        } finally {
            c22Var.close();
        }
    }

    public String toString() {
        return e();
    }

    public Object w(Type type) {
        return bh2.h(this, type, wj1.s());
    }
}
