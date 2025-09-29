package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.leancloud.ops.BaseOperation;
import com.alibaba.idst.nui.Constants;
import com.cofbro.hymvvmutils.base.RetrofitCreator;
import com.hyphenate.chat.MessageEncoder;
import defpackage.hx2;
import defpackage.lx2;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class zu2 {
    public static volatile boolean D = false;
    public static int a = -1;
    public static String b = "";
    public static String c = "6";
    public static String d = "4";
    public static String e = "9";
    public static String f = "8";
    public static Context g = null;
    public static volatile boolean h = true;
    public static Vector i = new Vector();
    public static Map j = new HashMap();
    public static String k = null;
    public static long l = 0;
    public static volatile boolean m = false;
    public static volatile ConcurrentHashMap n = new ConcurrentHashMap(8);
    public static volatile ConcurrentHashMap o = new ConcurrentHashMap(8);
    public static volatile ConcurrentHashMap p = new ConcurrentHashMap(8);
    public static boolean q = false;
    public static boolean r = false;
    public static int s = 5000;
    public static boolean t = true;
    public static boolean u = false;
    public static int v = 3;
    public static boolean w = true;
    public static boolean x = false;
    public static int y = 3;
    public static boolean z = false;
    public static ConcurrentHashMap A = new ConcurrentHashMap();
    public static ConcurrentHashMap B = new ConcurrentHashMap();
    public static ArrayList C = new ArrayList();
    public static Queue E = new LinkedList();

    public class a extends my2 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public a(String str, String str2, String str3, String str4) {
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
        }

        @Override // defpackage.my2
        public final void a() {
            e eVar = (e) zu2.p.get(this.b);
            if (eVar == null) {
                return;
            }
            b bVar = eVar.c;
            c cVarC = zu2.c(zu2.g, eVar.a, eVar.b, this.c, this.d, this.e);
            if (cVarC == null || bVar == null) {
                return;
            }
            bVar.a(cVarC);
        }
    }

    public interface b {
        void a(c cVar);
    }

    public static class c {
        public JSONObject a;
        public JSONObject b;
        public String c;
        public int d = -1;
        public long e = 0;
        public JSONObject f;
        public a g;
        public b h;
        public boolean i;

        public static class a {
            public boolean a;
            public boolean b;
            public JSONObject c;
        }

        public static class b {
            public boolean a;
        }
    }

    public static class d extends fx2 {
        public String o;
        public Map p;
        public String q;
        public String r;
        public String s;

        public d(Context context, lv2 lv2Var, String str, String str2, String str3, String str4) {
            super(context, lv2Var);
            this.o = str;
            this.p = null;
            this.q = str2;
            this.r = str3;
            this.s = str4;
            h(lx2.c.HTTPS);
            f(lx2.a.FIX);
        }

        public static String U(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // defpackage.fx2
        public final byte[] O() {
            return null;
        }

        @Override // defpackage.fx2
        public final byte[] P() {
            String strX = bv2.X(this.l);
            if (!TextUtils.isEmpty(strX)) {
                strX = fv2.a(new StringBuilder(strX).reverse().toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", TextUtils.isEmpty(this.o) ? "" : this.o);
            map.put("plattype", "android");
            map.put("ccver", Constants.ModeFullCloud);
            map.put("product", this.m.a());
            map.put(Constants.PREF_VERSION, this.m.e());
            map.put("output", "json");
            StringBuilder sb = new StringBuilder();
            sb.append(Build.VERSION.SDK_INT);
            map.put("androidversion", sb.toString());
            map.put("deviceId", strX);
            map.put("manufacture", Build.MANUFACTURER);
            Map map2 = this.p;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.p);
            }
            map.put("abitype", mv2.d(this.l));
            map.put(MessageEncoder.ATTR_EXT, this.m.g());
            return mv2.o(mv2.f(map));
        }

        @Override // defpackage.fx2
        public final String Q() {
            return "3.0";
        }

        @Override // defpackage.ev2, defpackage.lx2
        public final String m() {
            return U("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.r);
        }

        @Override // defpackage.lx2
        public final Map q() {
            if (TextUtils.isEmpty(this.s)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("host", this.s);
            return map;
        }

        @Override // defpackage.lx2
        public final String t() {
            return U("https://restsdk.amap.com/v3/iasdkauth", this.q);
        }

        @Override // defpackage.lx2
        public final String v() {
            return !TextUtils.isEmpty(this.s) ? this.s : super.v();
        }
    }

    public static class e {
        public lv2 a;
        public String b;
        public b c;

        public e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }
    }

    public static class f {
        public String a;
        public String b;
        public AtomicInteger c;

        public f(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = new AtomicInteger(i);
        }

        public static f d(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new f(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }

        public final int a() {
            AtomicInteger atomicInteger = this.c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public final void c(String str) {
            this.b = str;
        }

        public final String e() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.a);
                jSONObject.put("f", this.b);
                jSONObject.put("h", this.c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    public static class g {
        public static boolean a = true;
        public static boolean b = false;
        public static boolean c = true;
        public static int d = 0;
        public static boolean e = false;
        public static int f;
    }

    public static class h {
        public long a;
        public String b;

        public h(Long l, String str) {
            this.a = 0L;
            this.b = "";
            this.a = l.longValue();
            this.b = str;
        }
    }

    public static String A(String str, String str2) {
        return str2 + "_" + fv2.b(str.getBytes());
    }

    public static String B(List list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            String str = (String) list.get(0);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static void C(Context context) {
        if (context == null) {
            return;
        }
        h = tw2.l(context, "open_common", "a2", true);
    }

    public static void D(hx2.c cVar) {
        synchronized (C) {
            boolean z2 = false;
            for (int i2 = 0; i2 < C.size(); i2++) {
                try {
                    hx2.a aVar = (hx2.a) C.get(i2);
                    if (cVar.c.equals(aVar.b) && cVar.d.equals(aVar.e)) {
                        int i3 = cVar.q;
                        int i4 = aVar.f;
                        if (i3 == i4) {
                            z2 = true;
                            if (i4 == 1) {
                                aVar.j = ((aVar.m.get() * aVar.j) + cVar.f) / (aVar.m.get() + 1);
                            }
                            aVar.m.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                C.add(new hx2.a(cVar));
            }
            hx2.i();
        }
    }

    public static synchronized void E(String str, boolean z2) {
        p(str, z2, null, null, null);
    }

    public static boolean F() {
        Integer num;
        Context context = g;
        if (context == null) {
            return false;
        }
        String strV = bv2.V(context);
        return (TextUtils.isEmpty(strV) || (num = (Integer) j.get(strV.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    public static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ";15K;16H;17I;1A4;17S;183";
    }

    public static void H(Context context) {
        if (context == null) {
            return;
        }
        t = tw2.l(context, "open_common", "a13", true);
        w = tw2.l(context, "open_common", "a6", true);
        u = tw2.l(context, "open_common", "a7", false);
        s = tw2.a(context, "open_common", "a8", 5000);
        v = tw2.a(context, "open_common", "a9", 3);
        x = tw2.l(context, "open_common", "a10", false);
        y = tw2.a(context, "open_common", "a11", 3);
        z = tw2.l(context, "open_common", "a12", false);
    }

    public static void I(Context context, lv2 lv2Var, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", Constants.ModeFullCloud);
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", lv2Var.a());
        map.put("amap_sdk_version", lv2Var.f());
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            rx2 rx2Var = new rx2(context, "core", "2.0", "O001");
            rx2Var.a(string);
            sx2.d(rx2Var, context);
        } catch (xu2 unused) {
        }
    }

    public static void J(hx2.c cVar) {
        if (cVar != null && z) {
            synchronized (E) {
                E.offer(cVar);
                hx2.i();
            }
        }
    }

    public static boolean K() {
        Integer num;
        Context context = g;
        if (context == null) {
            return false;
        }
        String strV = bv2.V(context);
        return (TextUtils.isEmpty(strV) || (num = (Integer) j.get(strV.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    public static void L() {
        try {
            f fVarD = d(g, "IPV6_CONFIG_NAME", "open_common");
            String strC = mv2.c(System.currentTimeMillis(), "yyyyMMdd");
            if (!strC.equals(fVarD.b)) {
                fVarD.c(strC);
                fVarD.c.set(0);
            }
            fVarD.c.incrementAndGet();
            k(g, "IPV6_CONFIG_NAME", "open_common", fVarD);
        } catch (Throwable unused) {
        }
    }

    public static void M(Context context) {
        try {
            if (q) {
                return;
            }
            vv2.e = tw2.l(context, "open_common", "a4", true);
            vv2.f = tw2.l(context, "open_common", "a5", true);
            q = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized boolean N(String str) {
        try {
        } catch (Throwable th) {
            hw2.e(th, "at", "cslct");
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (p == null) {
            return false;
        }
        if (o == null) {
            o = new ConcurrentHashMap(8);
        }
        if (p.containsKey(str) && !o.containsKey(str)) {
            o.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            return true;
        }
        return false;
    }

    public static void O() {
        if (m) {
            return;
        }
        try {
            Context context = g;
            if (context == null) {
                return;
            }
            m = true;
            dv2.a().c(context);
            C(context);
            H(context);
            g.a = tw2.l(context, "open_common", "ucf", g.a);
            g.b = tw2.l(context, "open_common", "fsv2", g.b);
            g.c = tw2.l(context, "open_common", "usc", g.c);
            g.d = tw2.a(context, "open_common", "umv", g.d);
            g.e = tw2.l(context, "open_common", "ust", g.e);
            g.f = tw2.a(context, "open_common", "ustv", g.f);
        } catch (Throwable unused) {
        }
    }

    public static void P(Context context) {
        try {
            if (r) {
                return;
            }
            ov2.d = v(tw2.o(context, "open_common", "a16", ""), true);
            ov2.b = tw2.b(context, "open_common", "a17", ov2.a);
            r = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized void Q(String str) {
        if (o == null) {
            return;
        }
        if (o.containsKey(str)) {
            o.remove(str);
        }
    }

    public static synchronized h R(String str) {
        try {
            if (n == null) {
                n = new ConcurrentHashMap(8);
            }
        } catch (Throwable th) {
            hw2.e(th, "at", "glcut");
        }
        if (n.containsKey(str)) {
            return (h) n.get(str);
        }
        return new h(0L, "");
    }

    public static hx2.a S() {
        if (D) {
            return null;
        }
        synchronized (C) {
            try {
                if (D) {
                    return null;
                }
                Collections.sort(C);
                if (C.size() <= 0) {
                    return null;
                }
                hx2.a aVarClone = ((hx2.a) C.get(0)).clone();
                D = true;
                return aVarClone;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static hx2.c T() {
        synchronized (E) {
            try {
                hx2.c cVar = (hx2.c) E.poll();
                if (cVar != null) {
                    return cVar;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean U(String str) {
        f fVarD;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (t && A.get(str) == null) {
                Context context = g;
                if (context == null || (fVarD = d(context, A(str, "a14"), "open_common")) == null) {
                    return true;
                }
                if (fVarD.a() < v) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean W(String str) {
        f fVarD;
        try {
            if (!TextUtils.isEmpty(str) && x && B.get(str) == null) {
                Context context = g;
                if (context == null || (fVarD = d(context, A(str, "a15"), "open_common")) == null) {
                    return true;
                }
                if (fVarD.a() < y) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void X() {
        try {
            Context context = g;
            if (context != null) {
                String strV = bv2.V(context);
                if (!TextUtils.isEmpty(k) && !TextUtils.isEmpty(strV) && k.equals(strV) && System.currentTimeMillis() - l < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strV)) {
                    k = strV;
                }
            } else if (System.currentTimeMillis() - l < RetrofitCreator.Config.DEFAULT_TIMEOUT) {
                return;
            }
            l = System.currentTimeMillis();
            j.clear();
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        InetAddress address = it2.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!w((Inet6Address) address)) {
                                i2 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!w(inet4Address) && !inet4Address.getHostAddress().startsWith(mv2.u("FMTkyLjE2OC40My4"))) {
                                i2 |= 1;
                            }
                        }
                    }
                    if (i2 != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            j.put("WIFI", Integer.valueOf(i2));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            j.put("MOBILE", Integer.valueOf(i2));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            hw2.e(th, "at", "ipstack");
        }
    }

    public static long a(List list) {
        if (list == null) {
            return 0L;
        }
        try {
            if (list.size() <= 0) {
                return 0L;
            }
            String str = (String) list.get(0);
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.valueOf(str).longValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static c b(Context context, lv2 lv2Var, String str) {
        return x(context, lv2Var, str);
    }

    public static c c(Context context, lv2 lv2Var, String str, String str2, String str3, String str4) {
        return y(context, lv2Var, str, str2, str3, str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized zu2.f d(android.content.Context r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.Class<zu2> r0 = defpackage.zu2.class
            monitor-enter(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L29
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L2e
            r1 = r3
        Lc:
            java.util.Vector r4 = defpackage.zu2.i     // Catch: java.lang.Throwable -> L29
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L29
            if (r1 >= r4) goto L2e
            java.util.Vector r4 = defpackage.zu2.i     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> L29
            zu2$f r4 = (zu2.f) r4     // Catch: java.lang.Throwable -> L29
            if (r4 == 0) goto L2b
            java.lang.String r5 = zu2.f.g(r4)     // Catch: java.lang.Throwable -> L29
            boolean r5 = r7.equals(r5)     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L2b
            goto L2f
        L29:
            r6 = move-exception
            goto L6d
        L2b:
            int r1 = r1 + 1
            goto Lc
        L2e:
            r4 = r2
        L2f:
            if (r4 == 0) goto L33
            monitor-exit(r0)
            return r4
        L33:
            if (r6 != 0) goto L37
            monitor-exit(r0)
            return r2
        L37:
            java.lang.String r1 = ""
            java.lang.String r6 = defpackage.tw2.o(r6, r8, r7, r1)     // Catch: java.lang.Throwable -> L29
            zu2$f r6 = zu2.f.d(r6)     // Catch: java.lang.Throwable -> L29
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L29
            java.lang.String r8 = "yyyyMMdd"
            java.lang.String r8 = defpackage.mv2.c(r1, r8)     // Catch: java.lang.Throwable -> L29
            if (r6 != 0) goto L52
            zu2$f r6 = new zu2$f     // Catch: java.lang.Throwable -> L29
            r6.<init>(r7, r8, r3)     // Catch: java.lang.Throwable -> L29
        L52:
            java.lang.String r7 = zu2.f.b(r6)     // Catch: java.lang.Throwable -> L29
            boolean r7 = r8.equals(r7)     // Catch: java.lang.Throwable -> L29
            if (r7 != 0) goto L66
            r6.c(r8)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicInteger r7 = zu2.f.f(r6)     // Catch: java.lang.Throwable -> L29
            r7.set(r3)     // Catch: java.lang.Throwable -> L29
        L66:
            java.util.Vector r7 = defpackage.zu2.i     // Catch: java.lang.Throwable -> L29
            r7.add(r6)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            return r6
        L6d:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu2.d(android.content.Context, java.lang.String, java.lang.String):zu2$f");
    }

    public static String e(String str) {
        e eVar;
        if (!p.containsKey(str) || (eVar = (e) p.get(str)) == null) {
            return null;
        }
        return eVar.b;
    }

    public static void f(Context context) {
        if (context != null) {
            g = context.getApplicationContext();
        }
    }

    public static synchronized void g(Context context, lv2 lv2Var, String str, b bVar) {
        if (context == null || lv2Var == null) {
            return;
        }
        try {
            if (g == null) {
                g = context.getApplicationContext();
            }
            String strA = lv2Var.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            l(lv2Var);
            if (p == null) {
                p = new ConcurrentHashMap(8);
            }
            if (o == null) {
                o = new ConcurrentHashMap(8);
            }
            if (n == null) {
                n = new ConcurrentHashMap(8);
            }
            if (!p.containsKey(strA)) {
                e eVar = new e((byte) 0);
                eVar.a = lv2Var;
                eVar.b = str;
                eVar.c = bVar;
                p.put(strA, eVar);
                n.put(strA, new h(Long.valueOf(tw2.b(g, "open_common", strA, 0L)), tw2.o(g, "open_common", strA + "lct-info", "")));
                M(g);
                P(g);
            }
        } catch (Throwable th) {
            hw2.e(th, "at", "rglc");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0307 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(android.content.Context r20, defpackage.lv2 r21, java.lang.String r22, zu2.c r23, org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu2.h(android.content.Context, lv2, java.lang.String, zu2$c, org.json.JSONObject):void");
    }

    public static void i(Context context, lv2 lv2Var, Throwable th) {
        I(context, lv2Var, th.getMessage());
    }

    public static void j(Context context, String str) {
        yu2.b(context, str);
    }

    public static void k(Context context, String str, String str2, f fVar) {
        if (fVar == null || TextUtils.isEmpty(fVar.a)) {
            return;
        }
        String strE = fVar.e();
        if (TextUtils.isEmpty(strE) || context == null) {
            return;
        }
        SharedPreferences.Editor editorC = tw2.c(context, str2);
        editorC.putString(str, strE);
        tw2.f(editorC);
    }

    public static void l(lv2 lv2Var) {
        if (lv2Var != null) {
            try {
                if (TextUtils.isEmpty(lv2Var.a())) {
                    return;
                }
                String strF = lv2Var.f();
                if (TextUtils.isEmpty(strF)) {
                    strF = lv2Var.e();
                }
                if (TextUtils.isEmpty(strF)) {
                    return;
                }
                vv2.b(lv2Var.a(), strF);
            } catch (Throwable unused) {
            }
        }
    }

    public static void m(hx2.c cVar) {
        if (cVar == null || g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.c);
        map.put("hostname", cVar.e);
        map.put(BaseOperation.KEY_PATH, cVar.d);
        map.put("csid", cVar.a);
        map.put("degrade", String.valueOf(cVar.b.a()));
        map.put("errorcode", String.valueOf(cVar.q));
        map.put("errorsubcode", String.valueOf(cVar.r));
        map.put("connecttime", String.valueOf(cVar.i));
        map.put("writetime", String.valueOf(cVar.j));
        map.put("readtime", String.valueOf(cVar.m));
        map.put("datasize", String.valueOf(cVar.p));
        map.put("totaltime", String.valueOf(cVar.f));
        String string = new JSONObject(map).toString();
        "--埋点--".concat(String.valueOf(string));
        hx2.i();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            rx2 rx2Var = new rx2(g, "core", "2.0", "O008");
            rx2Var.a(string);
            sx2.d(rx2Var, g);
        } catch (xu2 unused) {
        }
    }

    public static synchronized void n(String str, long j2, String str2) {
        try {
            if (p != null && p.containsKey(str)) {
                if (n == null) {
                    n = new ConcurrentHashMap(8);
                }
                n.put(str, new h(Long.valueOf(j2), str2));
                Context context = g;
                if (context != null) {
                    SharedPreferences.Editor editorC = tw2.c(context, "open_common");
                    tw2.i(editorC, str, j2);
                    tw2.j(editorC, str + "lct-info", str2);
                    tw2.f(editorC);
                }
            }
        } catch (Throwable th) {
            hw2.e(th, "at", "ucut");
        }
    }

    public static void o(String str, String str2) {
        f fVarD = d(g, str, str2);
        String strC = mv2.c(System.currentTimeMillis(), "yyyyMMdd");
        if (!strC.equals(fVarD.b)) {
            fVarD.c(strC);
            fVarD.c.set(0);
        }
        fVarD.c.incrementAndGet();
        k(g, str, str2, fVarD);
    }

    public static synchronized void p(String str, boolean z2, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (o == null) {
                o = new ConcurrentHashMap(8);
            }
            o.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (p == null) {
                return;
            }
            if (p.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z2) {
                    gx2.j(true, str);
                }
                ly2.f().d(new a(str, str2, str3, str4));
            }
        } catch (Throwable th) {
            hw2.e(th, "at", "lca");
        }
    }

    public static void q(String str, boolean z2, boolean z3, boolean z4) {
        if (TextUtils.isEmpty(str) || g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(MessageEncoder.ATTR_URL, str);
        map.put("downLevel", String.valueOf(z2));
        int iL = bv2.L(g);
        String str2 = Constants.ModeFullCloud;
        map.put("ant", iL == 0 ? Constants.ModeFullMix : Constants.ModeFullCloud);
        if (z4) {
            map.put("type", z2 ? e : f);
        } else {
            map.put("type", z2 ? c : d);
        }
        if (z3) {
            str2 = Constants.ModeFullMix;
        }
        map.put("status", str2);
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            rx2 rx2Var = new rx2(g, "core", "2.0", "O002");
            rx2Var.a(string);
            sx2.d(rx2Var, g);
        } catch (xu2 unused) {
        }
    }

    public static void r(boolean z2, hx2.a aVar) {
        if (!D || aVar == null) {
            return;
        }
        synchronized (C) {
            if (z2) {
                try {
                    Iterator it = C.iterator();
                    while (it.hasNext()) {
                        hx2.a aVar2 = (hx2.a) it.next();
                        if (aVar2.b.equals(aVar.b) && aVar2.e.equals(aVar.e) && aVar2.f == aVar.f) {
                            if (aVar2.m == aVar.m) {
                                it.remove();
                                hx2.i();
                            } else {
                                aVar2.m.set(aVar2.m.get() - aVar.m.get());
                                hx2.i();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            D = false;
            Iterator it2 = C.iterator();
            hx2.i();
            while (it2.hasNext()) {
                hx2.a aVar3 = (hx2.a) it2.next();
                String str = aVar3.e;
                Objects.toString(aVar3.m);
                hx2.i();
            }
            hx2.i();
        }
    }

    public static void s(boolean z2, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            hx2.i();
            if (t || z2) {
                if ((x || !z2) && !TextUtils.isEmpty(str)) {
                    if (z2) {
                        if (B.get(str) != null) {
                            return;
                        }
                        B.put(str, Boolean.TRUE);
                        o(A(str, "a15"), "open_common");
                        return;
                    }
                    if (A.get(str) != null) {
                        return;
                    }
                    A.put(str, Boolean.TRUE);
                    o(A(str, "a14"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean t() {
        f fVarD;
        if (g != null) {
            X();
            if (!K()) {
                return false;
            }
            if (F()) {
                return true;
            }
        }
        return h && (fVarD = d(g, "IPV6_CONFIG_NAME", "open_common")) != null && fVarD.a() < 5;
    }

    public static synchronized boolean u(String str, long j2) {
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        h hVarR = R(str);
        long jLongValue = 0;
        if (j2 != (hVarR != null ? hVarR.a : 0L)) {
            if (o != null && o.containsKey(str)) {
                jLongValue = ((Long) o.get(str)).longValue();
            }
            if (SystemClock.elapsedRealtime() - jLongValue > 30000) {
                z2 = true;
            }
        }
        return z2;
    }

    public static boolean v(String str, boolean z2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z2;
            }
            String[] strArrSplit = URLDecoder.decode(str).split("/");
            return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z2;
        }
    }

    public static boolean w(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    public static c x(Context context, lv2 lv2Var, String str) {
        return y(context, lv2Var, str, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static zu2.c y(android.content.Context r22, defpackage.lv2 r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) throws defpackage.xu2 {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu2.y(android.content.Context, lv2, java.lang.String, java.lang.String, java.lang.String, java.lang.String):zu2$c");
    }

    public static lv2 z(String str) {
        e eVar = (e) p.get(str);
        if (eVar != null) {
            return eVar.a;
        }
        return null;
    }
}
