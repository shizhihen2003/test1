package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.leancloud.command.BlacklistCommandPacket;
import cn.leancloud.im.v2.Conversation;
import cn.leancloud.im.v2.LCIMMessageStorage;
import cn.leancloud.im.v2.messages.LCIMFileMessage;
import cn.leancloud.websocket.OKWebSocketClient;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.DateUtil;
import com.chaquo.python.internal.Common;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class gx2 {
    public static volatile ConcurrentHashMap a = new ConcurrentHashMap(8);
    public static volatile List b = Collections.synchronizedList(new ArrayList(8));
    public static volatile ConcurrentHashMap c = new ConcurrentHashMap(8);
    public static Random d = new Random();
    public static ConcurrentHashMap e = new ConcurrentHashMap(8);
    public static List f = Collections.synchronizedList(new ArrayList(16));

    public static class a {
        public String a;
        public int b;
        public double c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static class b {
        public mx2 a;
        public long b;

        public b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public static synchronized String a(String str, String str2) {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = zu2.g;
                        try {
                            if (b == null) {
                                b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !b.contains(str2)) {
                                b.add(str2);
                                String strD = tw2.d(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strD)) {
                                    h(str2, new JSONObject(strD));
                                }
                            }
                        } catch (Throwable th) {
                            hw2.e(th, "hlUtil", "llhl");
                        }
                        if (a != null && a.size() > 0) {
                            if (!a.containsKey(str2)) {
                                return str;
                            }
                            c cVar = (c) a.get(str2);
                            if (cVar == null) {
                                return str;
                            }
                            if (m(str, cVar, str2)) {
                                throw new xu2("服务QPS超限");
                            }
                            return p(str, cVar, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (xu2 e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                hw2.e(th2, "hlUtil", "pcr");
                return str;
            }
        } finally {
        }
    }

    public static void b() {
        try {
            Context context = zu2.g;
            if (context == null) {
                return;
            }
            sx2.e(q(), context);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void c(lv2 lv2Var, JSONObject jSONObject) {
        if (lv2Var == null) {
            return;
        }
        try {
            String strA = lv2Var.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            if (jSONObject == null) {
                e(strA);
            }
            if (!zu2.v(jSONObject.optString("able", null), false)) {
                e(strA);
            } else {
                tw2.e(zu2.g, "Yb3Blbl9odHRwX2NvbnRyb2w", strA, jSONObject.toString());
                h(strA, jSONObject);
            }
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "par");
        }
    }

    public static void d(c cVar, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            HashMap map = new HashMap(8);
            byte b2 = 0;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("api");
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (!strOptString.startsWith("/")) {
                            strOptString = "/".concat(strOptString);
                        }
                        if (strOptString.endsWith("/")) {
                            strOptString = strOptString.substring(0, strOptString.length() - 1);
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("periods");
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject2 != null) {
                                a aVar = new a(b2);
                                aVar.a = jSONObjectOptJSONObject2.optString("begin");
                                aVar.b = jSONObjectOptJSONObject2.optInt(LCIMFileMessage.DURATION);
                                aVar.c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cVar.a = map;
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "pbr");
        }
    }

    public static synchronized void e(String str) {
        try {
            if (a.containsKey(str)) {
                a.remove(str);
            }
            SharedPreferences.Editor editorC = tw2.c(zu2.g, "Yb3Blbl9odHRwX2NvbnRyb2w");
            tw2.g(editorC, str);
            tw2.f(editorC);
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "rc");
        }
    }

    public static void f(String str, c cVar) {
        try {
            if (a == null) {
                a = new ConcurrentHashMap(8);
            }
            a.put(str, cVar);
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "ucr");
        }
    }

    public static void g(String str, String str2, String str3) {
        try {
            Context context = zu2.g;
            if (context != null && !TextUtils.isEmpty(str)) {
                if (e == null) {
                    e = new ConcurrentHashMap(8);
                }
                synchronized (e) {
                    try {
                        if (e.containsKey(str2)) {
                            return;
                        }
                        e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(LCIMMessageStorage.COLUMN_TIMESTAMP, System.currentTimeMillis());
                        jSONObject.put("type", vv2.l);
                        jSONObject.put(Conversation.NAME, str);
                        jSONObject.put(Constants.PREF_VERSION, vv2.a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        rx2 rx2Var = new rx2(context, "core", "2.0", "O005");
                        rx2Var.a(string);
                        sx2.d(rx2Var, context);
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void h(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            d(cVar, jSONObject);
            r(cVar, jSONObject);
            if (cVar.b == null && cVar.a == null) {
                e(str);
            } else {
                f(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static void i(URL url, mx2 mx2Var) {
        List list;
        try {
            if (c == null) {
                c = new ConcurrentHashMap(8);
            }
            Map map = mx2Var.b;
            if (map != null && map.containsKey("nb") && (list = (List) mx2Var.b.get("nb")) != null && list.size() > 0) {
                byte b2 = 0;
                String[] strArrSplit = ((String) list.get(0)).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i = Integer.parseInt(strArrSplit[0]);
                long j = Integer.parseInt(strArrSplit[1]);
                b bVar = new b(b2);
                bVar.a = mx2Var;
                if (j <= 0) {
                    j = 30;
                }
                bVar.b = SystemClock.elapsedRealtime() + (j * 1000);
                if (i == 1) {
                    c.put(Common.ASSET_APP, bVar);
                } else {
                    if (i != 2 || url == null) {
                        return;
                    }
                    c.put(url.getPath(), bVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(boolean z, String str) {
        try {
            Context context = zu2.g;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(LCIMMessageStorage.COLUMN_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    jSONObject.put("type", vv2.i);
                } else {
                    jSONObject.put("type", vv2.h);
                }
                jSONObject.put(Conversation.NAME, str);
                jSONObject.put(Constants.PREF_VERSION, vv2.a(str));
                String string = jSONObject.toString();
                rx2 rx2Var = new rx2(context, "core", "2.0", "O005");
                rx2Var.a(string);
                sx2.d(rx2Var, context);
            }
        } catch (Throwable unused) {
        }
    }

    public static void k(boolean z, String str, String str2, int i) {
        try {
            Context context = zu2.g;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(LCIMMessageStorage.COLUMN_TIMESTAMP, System.currentTimeMillis());
                String strA = vv2.a(str);
                if (z) {
                    jSONObject.put("type", vv2.k);
                } else {
                    jSONObject.put("type", vv2.j);
                }
                jSONObject.put(Conversation.NAME, str);
                jSONObject.put(Constants.PREF_VERSION, strA);
                jSONObject.put("uri", Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                rx2 rx2Var = new rx2(context, "core", "2.0", "O005");
                rx2Var.a(string);
                if (f == null) {
                    f = Collections.synchronizedList(new ArrayList(16));
                }
                synchronized (f) {
                    try {
                        f.add(rx2Var);
                        if (f.size() >= 15) {
                            b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean l(a aVar) {
        if (aVar == null || aVar.c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(aVar.a) && aVar.b > 0) {
            long timeInMillis = jCurrentTimeMillis - mv2.h(aVar.a, DateUtil.DEFAULT_FORMAT_TIME).getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < aVar.b * OKWebSocketClient.CODE.NORMAL_CLOSE) {
                if (aVar.c == 0.0d) {
                    return true;
                }
                if (d == null) {
                    d = new Random();
                }
                d.setSeed(UUID.randomUUID().hashCode() + jCurrentTimeMillis);
                if (d.nextDouble() > aVar.c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(String str, c cVar, String str2) {
        Map map;
        try {
            map = cVar.a;
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "inb");
        }
        if (map != null && map.size() > 0) {
            if (map.containsKey("*")) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (n((List) ((Map.Entry) it.next()).getValue())) {
                        k(false, str2, str, 1);
                        return true;
                    }
                }
            } else {
                String path = Uri.parse(str).getPath();
                if (map.containsKey(path) && n((List) map.get(path))) {
                    k(false, str2, str, 2);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean n(List list) {
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (l((a) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static mx2 o(String str, String str2) {
        Uri uri;
        if (c == null) {
            return null;
        }
        if (c.containsKey(Common.ASSET_APP)) {
            b bVar = (b) c.get(Common.ASSET_APP);
            if (SystemClock.elapsedRealtime() <= bVar.b) {
                mx2 mx2Var = bVar.a;
                if (mx2Var != null) {
                    mx2Var.e = false;
                }
                k(true, str2, str, 1);
                return mx2Var;
            }
            c.remove(Common.ASSET_APP);
        } else if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
            String path = uri.getPath();
            if (c.containsKey(path)) {
                b bVar2 = (b) c.get(path);
                if (SystemClock.elapsedRealtime() <= bVar2.b) {
                    mx2 mx2Var2 = bVar2.a;
                    if (mx2Var2 != null) {
                        mx2Var2.e = false;
                    }
                    k(true, str2, str, 2);
                    return mx2Var2;
                }
                c.remove(path);
            }
        }
        return null;
    }

    public static String p(String str, c cVar, String str2) {
        try {
            Map map = cVar.b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (!map.containsKey(authority)) {
                    return str;
                }
                String str3 = (String) map.get(authority);
                str = uri.buildUpon().authority(str3).toString();
                g(str2, authority, str3);
                return str;
            }
            return str;
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "pdr");
            return str;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:12:0x001f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.util.List q() {
        /*
            r0 = 0
            java.util.List r1 = defpackage.gx2.f     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.List r2 = defpackage.gx2.f     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L26
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r2 <= 0) goto L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
            java.util.List r0 = defpackage.gx2.f     // Catch: java.lang.Throwable -> L1f
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L1f
            java.util.List r0 = defpackage.gx2.f     // Catch: java.lang.Throwable -> L1f
            r0.clear()     // Catch: java.lang.Throwable -> L1f
            r0 = r2
            goto L26
        L1f:
            r0 = move-exception
            goto L28
        L21:
            r2 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
            goto L28
        L26:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            goto L2b
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r0     // Catch: java.lang.Throwable -> L2a
        L2a:
            r0 = r2
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx2.q():java.util.List");
    }

    public static void r(c cVar, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("domainMap");
            if (jSONObjectOptJSONObject == null || (jSONArrayNames = jSONObjectOptJSONObject.names()) == null) {
                return;
            }
            HashMap map = new HashMap(8);
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayNames.optString(i);
                map.put(strOptString, jSONObjectOptJSONObject.optString(strOptString));
            }
            cVar.b = map;
        } catch (Throwable th) {
            hw2.e(th, "hlUtil", "pdr");
        }
    }

    public static class c {
        public Map a;
        public Map b;

        public c() {
            this.a = new HashMap(8);
            this.b = new HashMap(8);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.a.equals(cVar.a) && this.b.equals(cVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map map = this.a;
            int iHashCode = map != null ? map.hashCode() : 0;
            Map map2 = this.b;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }
}
