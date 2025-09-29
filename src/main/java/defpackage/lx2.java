package defpackage;

import android.text.TextUtils;
import defpackage.ex2;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class lx2 {
    public String g;
    public boolean h;
    public boolean i;
    public int a = 20000;
    public int b = 20000;
    public Proxy c = null;
    public boolean d = false;
    public int e = 20000;
    public boolean f = true;
    public a j = a.NORMAL;
    public b k = b.FIRST_NONDEGRADE;

    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);

        public int a;

        a(int i) {
            this.a = i;
        }
    }

    public enum b {
        FIRST_NONDEGRADE(0),
        NEVER_GRADE(1),
        DEGRADE_BYERROR(2),
        DEGRADE_ONLY(3),
        FIX_NONDEGRADE(4),
        FIX_DEGRADE_BYERROR(5),
        FIX_DEGRADE_ONLY(6);

        public int a;

        b(int i) {
            this.a = i;
        }

        public final int a() {
            return this.a;
        }

        public final boolean b() {
            int i = this.a;
            return i == FIRST_NONDEGRADE.a || i == NEVER_GRADE.a || i == FIX_NONDEGRADE.a;
        }

        public final boolean c() {
            int i = this.a;
            return i == DEGRADE_BYERROR.a || i == DEGRADE_ONLY.a || i == FIX_DEGRADE_BYERROR.a || i == FIX_DEGRADE_ONLY.a;
        }

        public final boolean d() {
            int i = this.a;
            return i == DEGRADE_BYERROR.a || i == FIX_DEGRADE_BYERROR.a;
        }

        public final boolean e() {
            return this.a == NEVER_GRADE.a;
        }
    }

    public enum c {
        HTTP(0),
        HTTPS(1);

        public int a;

        c(int i) {
            this.a = i;
        }
    }

    private String c(String str) {
        byte[] bArrU = u();
        if (bArrU == null || bArrU.length == 0) {
            return str;
        }
        Map mapS = s();
        HashMap map = ex2.e;
        if (map != null) {
            if (mapS != null) {
                mapS.putAll(map);
            } else {
                mapS = map;
            }
        }
        if (mapS == null) {
            return str;
        }
        String strH = hx2.h(mapS);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("?");
        stringBuffer.append(strH);
        return stringBuffer.toString();
    }

    public static String d(Map map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return k((String) map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            hw2.e(th, "ht", "pnfh");
            return null;
        }
    }

    private static String k(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i = 0;
                    String str3 = "";
                    while (true) {
                        if (i >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains("product")) {
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(vv2.a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    vv2.b(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            hw2.e(th, "ht", "pnfp");
        }
        return strTrim;
    }

    public final a A() {
        return this.j;
    }

    public final boolean B() {
        return this.d;
    }

    public final void C() {
        this.d = true;
    }

    public final boolean D() {
        return this.i;
    }

    public final ex2.a E() {
        return null;
    }

    public final b F() {
        return this.k;
    }

    public final int G() {
        return this.e;
    }

    public final void H() {
        this.f = false;
    }

    public final String I() {
        return this.g;
    }

    public final boolean a() {
        return this.h;
    }

    public final String b() {
        String strN;
        try {
            strN = n();
            try {
                if (TextUtils.isEmpty(strN)) {
                    strN = this.d ? k(((fx2) this).S()) : d(q());
                }
            } catch (Throwable th) {
                th = th;
                hw2.e(th, "ht", "pnfr");
                return strN;
            }
        } catch (Throwable th2) {
            th = th2;
            strN = "";
        }
        return strN;
    }

    public final void e(int i) {
        this.a = i;
    }

    public final void f(a aVar) {
        this.j = aVar;
    }

    public final void g(b bVar) {
        this.k = bVar;
    }

    public final void h(c cVar) {
        this.i = cVar == c.HTTPS;
    }

    public final void i(Proxy proxy) {
        this.c = proxy;
    }

    public final void j(boolean z) {
        this.h = z;
    }

    public final void l(int i) {
        this.b = i;
    }

    public String m() {
        return t();
    }

    public String n() {
        return "";
    }

    public final void o(int i) {
        this.e = i;
    }

    public boolean p() {
        return this.f;
    }

    public abstract Map q();

    public final void r(String str) {
        this.g = str;
    }

    public abstract Map s();

    public abstract String t();

    public byte[] u() {
        return null;
    }

    public String v() {
        return "";
    }

    public final String w() {
        return c(t());
    }

    public final String x() {
        return c(m());
    }

    public final int y() {
        return this.a;
    }

    public final Proxy z() {
        return this.c;
    }
}
