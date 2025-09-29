package defpackage;

import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public class xg2 {
    public static String e = j.b(hv0.class);
    public static final Map f = new a();
    public final String a;
    public final Class[] b;
    public ib1 c = null;
    public boolean d;

    public static class a extends HashMap {
        public a() {
            put("int", "I");
            put("boolean", "Z");
            put("byte", "B");
            put("char", "C");
            put("short", "S");
            put("float", "F");
            put("long", "J");
            put("double", "D");
        }
    }

    public xg2(String str, Class[] clsArr) {
        this.a = str;
        this.b = clsArr;
    }

    public final boolean a(wg2 wg2Var, String str) {
        String strC = wg2Var.c();
        StringBuilder sb = new StringBuilder();
        while (strC.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            sb.append('[');
            strC = strC.substring(0, strC.length() - 2);
        }
        if (sb.length() != 0) {
            Map map = f;
            if (map.containsKey(strC)) {
                sb.append((String) map.get(strC));
                strC = sb.toString();
            } else {
                sb.append('L');
                sb.append(strC);
                sb.append(';');
                strC = sb.toString();
            }
        }
        return strC.equals(str);
    }

    public String[] b() {
        ib1 ib1Var = this.c;
        return (ib1Var == null || !ib1Var.e) ? new String[0] : ib1Var.a().split(",");
    }

    public boolean c() {
        return this.d;
    }

    public void d(String str) {
        if (e.equals(str)) {
            this.d = true;
        }
    }

    public ib1 e(int i, String str, String str2) {
        if (this.c != null || !str.equals(this.a)) {
            return null;
        }
        wg2[] wg2VarArrA = wg2.a(str2);
        int i2 = 0;
        for (wg2 wg2Var : wg2VarArrA) {
            String strC = wg2Var.c();
            if (strC.equals("long") || strC.equals("double")) {
                i2++;
            }
        }
        if (wg2VarArrA.length != this.b.length) {
            return null;
        }
        for (int i3 = 0; i3 < wg2VarArrA.length; i3++) {
            if (!a(wg2VarArrA[i3], this.b[i3].getName())) {
                return null;
            }
        }
        ib1 ib1Var = new ib1(!Modifier.isStatic(i) ? 1 : 0, wg2VarArrA.length + i2);
        this.c = ib1Var;
        return ib1Var;
    }
}
